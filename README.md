# Pecunia

A Clojure service for modeling and working with financial transactions, built with Clojure, Pedestal, Schema, and Jetty.

## About the name

*Pecunia* is Latin for "money" or "wealth". The name captures the project's focus on financial transactions and the rules that describe them.

The word is related to *pecus*, Latin for "cattle"—a reminder of how closely early ideas of wealth were tied to livestock and property. In this project, *pecunia* is a simple name for exploring the foundations of a financial service: typed transaction data, transaction state, and the operations built around them.

## Requirements

- Java 25
- [Leiningen](https://leiningen.org/) 2.13.0

## Running

```sh
lein run                 # serves on port 8080
PORT=3000 lein run       # or on the port in PORT
curl http://localhost:8080/hello
```

With containers (Docker or Podman):

```sh
docker compose up --build
```

## Development

```sh
lein test            # tests, with schema validation in the transaction tests
lein lint            # clj-kondo
lein cljfmt check    # formatting; `lein cljfmt fix` rewrites files
lein uberjar         # builds target/uberjar/pecunia.jar
```

## Layout

| Path | Contents |
| --- | --- |
| `src/pecunia/models` | Schemas for transaction data |
| `src/pecunia/logic` | Operations on transactions |
| `src/pecunia/diplomat` | HTTP server (Pedestal on Jetty) |

`pay-in-installments` splits an amount (an integer) into integer installments that add up to the amount, giving the remainder to the first ones:

```clojure
(pay-in-installments transaction 3) ; amount 10000 => [3334 3333 3333]
```

## License

See [LICENSE](LICENSE).
