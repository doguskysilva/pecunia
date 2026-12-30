(defproject pecunia "0.1.0-SNAPSHOT"
  :description "A service for modeling and working with financial transactions"
  :url "https://github.com/doguskysilva/pecunia"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [prismatic/schema "1.4.2"]
                 [io.pedestal/pedestal.jetty "1.0.0"]
                 [org.slf4j/slf4j-simple "2.0.20"]]
  :plugins [[dev.weavejester/lein-cljfmt "0.16.6"]]
  :source-paths ["src"]
  :resource-paths ["resources"]
  :main ^:skip-aot pecunia.core
  :target-path "target/%s"
  :uberjar-name "pecunia.jar"
  :profiles {:dev {:source-paths ["dev"]
                   :dependencies [[cider/cider-nrepl "0.65.1"]
                                  [prismatic/schema-generators "0.1.5"]
                                  [org.clojure/test.check "1.1.3"]]
                   :injections [(require 'user)]}
             :kondo {:dependencies [[clj-kondo "2026.12.07"]]}
             :uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}}
  :aliases {"lint" ["with-profile" "+kondo" "run" "-m" "clj-kondo.main"
                    "--lint" "src" "test" "dev" "--fail-level" "warning"]})
