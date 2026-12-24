# Developer guide

How another plugin reads Venture & Co. and feeds it: companies and shares, revenue and expenses,
industry providers and events. Everything here is the public API
(`me.jaymar921.venture.api`). Nothing else in the plugin is a contract: it can change in any release.

API version 1 (`venture-api` 1.0.0).

## Setup

The API ships inside the plugin jar. Compile against `venture-api` with `provided` scope, so it is
not packed into your jar:

```xml
<dependency>
    <groupId>me.jaymar921</groupId>
    <artifactId>venture-api</artifactId>
    <version>1.0.0</version>
    <scope>provided</scope>
</dependency>
```

The jar is not in a public Maven repository. Take it from `releases/1.0.0/` in the
[API repository](https://github.com/JnH-Projects/Venture-and-Co-API) and put it in your local one:

```
mvn install:install-file -Dfile=venture-api-1.0.0.jar
```

Or run `mvn install` in that repository, which builds it from the sources.

In your `plugin.yml`:

```yaml
softdepend: [VentureAndCo]
```

Then fetch the service in `onEnable`. Venture registers it while it enables, so it is there for
every plugin that soft-depends on it:

```java
RegisteredServiceProvider<VentureAPI> found = getServer().getServicesManager().getRegistration(VentureAPI.class);
VentureAPI venture = found == null ? null : found.getProvider();   // null: not installed
```

To keep your plugin loading without Venture, name no Venture class in your main class: check
`getServer().getPluginManager().isPluginEnabled("VentureAndCo")` first and keep everything that
names the API in a class of its own.

## Rules that hold everywhere

- **Ready.** Venture opens its ledger and reads its companies and market off the server threads
  after it enables. Until `isReady()` is true, reads are empty and money calls answer
  `NOT_READY`. Poll it, or wait for the first event.
- **Money.** Amounts are `long` minor units of the server's one currency: cents when
  `getCurrencyScale()` is 2, whole units at 0 (XP levels are always 0). `format(amount)` writes one
  the way players see it.
- **No money from nowhere.** Revenue is money a player actually pays into a company; an expense is
  money a company actually pays out to a player. Every money call moves the money and books it in
  one step, or does neither.
- **The owner's money is not revenue.** The owner cannot be the payer of revenue or the payee of an
  expense (`OWN_COMPANY`): putting money in or taking it out is owner money, and statements show it
  as such.
- **Keys.** Each money call takes an optional key. The same key never moves money twice: the second
  call answers `ALREADY_DONE` and moves nothing, also after a restart. Keys are shared by every
  plugin, so start yours with your plugin's name (`myplugin:ride:1234`). Venture's own keys can never
  be hit by yours.
- **Threads.** Every method is safe from any thread, and on Folia from any region. Reads come from
  memory. Money calls return a `CompletableFuture` at once and complete off the server threads:
  never call `get()` or `join()` on one from a server thread. To act on a player afterwards, hop
  back with your own scheduler (on Folia, the player's).
- **Returns.** Lists are never null, cannot be changed, and are copies. Lookups return null when
  there is nothing by that id.
- **Compatibility.** Methods, events and enum values are only ever added. `getApiVersion()` rises
  when one is; check it before calling something newer than the version you built against.

## Methods

| Method | What it does |
|---|---|
| `getApiVersion()` | The contract's version, 1 for now |
| `getPluginVersion()` | The running Venture version |
| `isReady()` | Whether the ledger, companies and market are loaded |
| `getCurrency()` | The currency in use: `kumandra`, `vault` or `xp` |
| `getCurrencyScale()` | Its decimals: 2 for cents, 0 for whole units |
| `format(amount)` | An amount as players see it |
| `getCompanies()` | Every active company, by stock code |
| `getCompany(id)` | A company by id, or null |
| `getCompanyByCode(code)` | A company by stock code, without case, or null |
| `getCompaniesOf(player)` | The companies a player owns or works for, owned first |
| `getIndustries()` | The industries the server allows |
| `getShares(companyId)` | Shares: how many, IPO and last price, book value per share, IPO open |
| `getShareholders(companyId)` | Every holder of a listed company, most shares first; a holder can be another company, then the UUID is its company id |
| `getHoldings(player)` | Every company a player holds shares in |
| `recordRevenue(company, payer, amount, category, reason, key)` | The payer's wallet pays the treasury, booked as revenue `api:<category>` |
| `recordExpense(company, payee, amount, category, reason, key)` | The treasury pays the payee's wallet, booked as an expense `api:<category>` |
| `registerIndustryProvider(provider)` | Adds a provider that can earn for companies in its industries |
| `unregisterIndustryProvider(id)` | Removes it; call it in your `onDisable` |
| `earn(provider, company, payer, amount, reason, key)` | The payer's wallet pays the treasury, booked as revenue `provider:<id>` |

Limits: a category or provider id is lower case letters, digits and `-`, 1 to 23 long; a reason
is 1 to 64 letters; a key 1 to 100.

### Data classes

- `CompanyInfo`: id (never changes), code, name, industry, owner, founded, members and their
  `CompanyRole` (`OWNER`, `MANAGER`, `ACCOUNTANT`, `EMPLOYEE`), listed.
- `ShareInfo`: listed, shares, IPO price, last price (the IPO price before the first trade),
  traded yet, book value per share (`OptionalLong`, empty before the first statement), market
  value, IPO open. Book value is shown beside the price in game, so players see the difference.
- `HoldingInfo`: company, player, shares held, shares in open sell orders.
- `MoneyResult`: `DONE`, `ALREADY_DONE`, `NOT_READY`, `UNKNOWN_COMPANY`, `UNKNOWN_PROVIDER`,
  `WRONG_INDUSTRY`, `BAD_AMOUNT`, `BAD_REASON`, `OWN_COMPANY`, `NOT_ENOUGH_WALLET`,
  `NOT_ENOUGH_FUNDS`, `NO_ACCOUNT`, `OFFLINE`, `BUSY`, `ERROR`. `isSuccess()` is true for the first
  two only. `OFFLINE` comes with XP, which can only reach online players.

## Revenue and expenses

Use these when your plugin sells something on a company's behalf, or buys something for it. The
amounts land in the company's statements under your category, beside its shop and invoice income:

```java
venture.recordRevenue(company.getId(), rider, 250, "rides", "Roller coaster ride", "themepark:ride:" + rideId)
        .thenAccept(result -> {
            if (!result.isSuccess()) getLogger().info("Ride not paid: " + result);
        });
```

```java
venture.recordExpense(company.getId(), supplier, 1_000, "supplies", "Ore carts", "themepark:carts:" + orderId);
```

An expense the treasury cannot cover answers `NOT_ENOUGH_FUNDS` and moves nothing.

## Industry providers

A provider is a plugin that earns for companies in some industries, such as a fishing plugin paying
a fishing company from its members' sales. Register it once Venture is ready, and again after
Venture restarts; providers are not saved.

```java
venture.registerIndustryProvider(new IndustryProvider() {
    public String id() { return "anglers"; }
    public Set<String> industries() { return Collections.singleton("fishing"); }
});

// Later, when a member sells a catch:
venture.earn("anglers", company.getId(), seller, share, "Share of a catch", "anglers:" + saleId);
```

A company in another industry answers `WRONG_INDUSTRY`. Revenue is booked as `provider:anglers`.

## Events

All in `me.jaymar921.venture.api.event`. Each tells of something already written down, so none can
be cancelled. They are fired off the server threads (`isAsynchronous()` is true), one after
another in the order things happened. Do not touch the world or a player in a handler: schedule
that on the right thread.

| Event | When | What it carries |
|---|---|---|
| `CompanyFoundedEvent` | A founding is paid and the company is active | id, code, name, industry, owner, capital |
| `IpoOpenedEvent` | An IPO, or an offering of new shares shareholders voted for, takes subscriptions | id, code, shares offered, price, minimum, closes, follow-on |
| `IpoEndedEvent` | It ended: listed, or failed and everyone is owed their money back | id, code, succeeded, sold, raised, total shares, follow-on |
| `SharesTradedEvent` | Two orders met; one event per trade | id, code, trade id, buyer, seller (a player, or a company under its company id), shares, price, both fees |
| `DividendPaidEvent` | A dividend left the treasury; each holder is owed their part | id, code, statement, amount, per share, shares, holders |
| `VoteOpenedEvent` | Shareholders were asked to vote | id, code, vote id, kind, proposer, votes in all, closes |
| `VoteEndedEvent` | A vote ended; what passed is already carried out | id, code, vote id, kind, result, yes, no |
| `CompanyWoundUpEvent` | A company was wound up and no longer exists | id, code, name, owner, reason, cash, wages, debts, shareholders |

Kinds of vote: `dividend`, `new-shares`, `remove-owner`. Results: `passed`, `failed`, `lapsed`
(its dividend was settled first), `cancelled` (the company was wound up; the code is then empty).
Reasons for a wind-up: `owner` (declared bankrupt), `admin`, `unpaid-wages`, `unpaid-debts` (it could not pay its lenders).

Order: a passed new-shares vote opens its offering first, so `IpoOpenedEvent` comes before its
`VoteEndedEvent`. A company wound up with a vote open fires `CompanyWoundUpEvent`, then the vote's
`VoteEndedEvent` (cancelled) within a minute.

```java
@EventHandler
public void onDividend(DividendPaidEvent event) {
    getLogger().info(event.getCode() + " paid " + venture.format(event.getPerShare()) + " a share");
}
```

## Built-in integrations

- **Fish Tales.** With Fish Tales installed, a member of a fishing company (not its owner) pays it a share of
  each sale at the Fish Tales market (`integrations.fishtales.company-share`, default 20%), booked
  as `provider:fishtales`. Venture listens to `FishSellEvent` at MONITOR, ignores cancelled
  sales, and takes the share only once the seller's wallet shows the sale was paid. Owners pay
  nothing, as that would be their own money. See *Integrations* in its `config.yml`.
- **Farm Tales.** Nothing yet: Farm Tales has no produce API or harvest event to listen to, and
  Venture never reaches into another plugin's internals.
- **Bulwark & Co.** With Bulwark & Co. 1.1 or newer (its API version 2), Venture registers two of
  Bulwark's services itself, so neither plugin needs the other and Venture's own API is unchanged:
  - an `AccountProvider` with id `venture`. Every company is an account, `venture:<company id>`,
    that can hold Bulwark policies (treasury, premises, stock). A premium leaves the treasury for
    the ledger's `bulwark` outside account and is booked as an `insurance` expense; whatever Bulwark
    pays back (claims, refunds, a dissolved insurance company's leftovers, the profit sweep) comes
    from there as `insurance-claims` revenue. Both happen at most once per Bulwark key (stored as
    `bulwark:<key>`), and a key that moved still answers done after a restart or a wind-up. The owner,
    and roles with the `insure` permission (managers by default), act for the company in Bulwark
    (`/bulwark account use`).
  - a `CompanyOwner`. Founding a Bulwark insurance company needs a Venture company the founder owns
    in `integrations.bulwark.industry` (default `insurance`) that has no open Bulwark company yet; the
    two are linked. When the Venture company is wound up, Bulwark hears the account is gone and winds
    its company up by its own rules.

  Without Bulwark, or with `integrations.bulwark.enabled` off, nothing is registered and the company
  menus link to its page instead (`integrations.bulwark.advertise`). Note that Bulwark charges a
  linked insurance company's founding capital through the same `charge`, so it shows as an
  `insurance` expense, and its money comes back as `insurance-claims` revenue.
