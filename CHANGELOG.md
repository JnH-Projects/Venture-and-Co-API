# Venture API changelog

Additive only: nothing released is renamed, removed or changed. `getApiVersion()` rises with each
entry.

## 1 (`venture-api` 1.0.0)

- `VentureAPI` through the services manager: plugin and API version, `isReady()`, the currency
  and its scale, `format`.
- Companies: `getCompanies`, `getCompany`, `getCompanyByCode`, `getCompaniesOf`, `getIndustries`,
  with `CompanyInfo` and `CompanyRole`.
- Shares: `getShares`, `getShareholders`, `getHoldings`, with `ShareInfo` and `HoldingInfo`.
- Money: `recordRevenue`, `recordExpense`, answered with `MoneyResult`.
- Industry providers: `IndustryProvider`, `registerIndustryProvider`, `unregisterIndustryProvider`,
  `earn`.
- Events, all asynchronous and not cancellable (`VentureEvent`): `CompanyFoundedEvent`,
  `IpoOpenedEvent`, `IpoEndedEvent`, `SharesTradedEvent`, `DividendPaidEvent`, `VoteOpenedEvent`,
  `VoteEndedEvent`, `CompanyWoundUpEvent`.
