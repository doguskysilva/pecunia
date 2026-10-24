(defproject pecunia "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]
                 [prismatic/schema "1.4.2"]
                 [prismatic/schema-generators "0.1.5"]
                 [cider/cider-nrepl "0.62.2"]
                 [io.pedestal/pedestal.jetty "0.7.2"]
                 [org.slf4j/slf4j-simple "2.0.13"]]
  :source-paths ["src" "dev"]
  :resource-paths ["resources"]
  :main ^:skip-aot pecunia.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}}
  :injections
  [(require 'user)])
