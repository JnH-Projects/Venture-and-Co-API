# Venture & Co. API

The public API of [Venture & Co.](https://www.jhprojects.dev/venture-and-co), a free plugin for Spigot, Paper and Folia
where players found companies, take them public and invest in each other, with in-game money only.

With it another plugin can read companies and shares, record revenue and expenses, earn for the companies of an industry,
and listen to foundings, IPOs, trades, dividends, votes and wind-ups. The API only ever grows: nothing released is renamed
or removed.

- `src/`: the interfaces, data classes and events (Java 16, no implementation).
- `releases/`: the built jar of each API version, to compile against. Servers do not need it.
- `docs/developer-guide.md`: how to depend on it, every method and event, and worked examples.
- `CHANGELOG.md`: what each API version added.
- `PLUGIN_VERSION`: the Venture & Co. version this copy of the API belongs to.

This repository is a mirror. The API is written in the plugin's repository and copied here at each release.

## License

The API jar, sources and documentation are [MIT](LICENSE). The Venture & Co. plugin is not.
