# Agent notes

Clojure service built with Leiningen, Pedestal (connector API, Jetty) and Schema, on Java 25.

## Before committing

```sh
lein lint && lein cljfmt check && lein test
```

CI runs the same three, then `lein uberjar`.

## Conventions

- Keep the layers: `models` holds schemas, `logic` holds pure functions, `diplomat` holds I/O.
- Annotate functions with `s/defn`. Validation is off at runtime, so turn it on in tests with
  `(use-fixtures :once schema.test/validate-schemas)` and check business rules explicitly in the code.
- Money amounts are integers. Never return ratios or floats for them.
- Routes are tested with `io.pedestal.connector.test/response-for`, without starting a server.
- Stay on Leiningen; dependencies live in `project.clj` and are updated by hand (Dependabot cannot read it).
- Development-only code and dependencies go in the `:dev` profile, not in the uberjar.
