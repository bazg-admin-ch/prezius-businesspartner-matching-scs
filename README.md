# prezius-businesspartner-matching-scs

Prezius Business Partner Matching reconciles legacy registration owners with current business-partner records in the Swiss Federal Office for Customs and Border Security's precious-metal control system.

## Features

- List unmatched legacy registration owners.
- Search and filter current business-partner records.
- Publish confirmed matches as events for connected services.

## Build and usage

Use Java 25, Maven and Node.js 22 with npm. Run `mvn verify` from the repository root to build and test the modules. The Angular application is in `prezius-businesspartner-matching-scs-ui`; its `package.json` provides build, test and development-server commands.

Builds require access to the configured artifact repositories. Configure database, messaging, authentication, business-partner data and registration-service integrations before starting the executable backend JAR. The published source does not include legacy data or a complete deployment environment.

## Contributions

This repository is published for transparency. We do not accept contributions from the public. See [CONTRIBUTING.md](CONTRIBUTING.md) for details.

## License

Licensed under the [Apache License 2.0](LICENSE).
See [third-party licenses](THIRD-PARTY-LICENSES.md) for dependency notices.
