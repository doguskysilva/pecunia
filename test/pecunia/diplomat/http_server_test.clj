(ns pecunia.diplomat.http-server-test
  (:require [clojure.test :refer [deftest testing is]]
            [io.pedestal.connector.test :refer [response-for]]
            [pecunia.diplomat.http-server :as http-server]))

(deftest hello-route-test
  (let [connector (http-server/create-connector http-server/default-port)]
    (testing "GET /hello greets the caller"
      (let [response (response-for connector :get "/hello")]
        (is (= 200 (:status response)))
        (is (= "Hello, World!" (:body response)))))

    (testing "unknown routes are not found"
      (is (= 404 (:status (response-for connector :get "/nope")))))))

(deftest parse-port-test
  (testing "uses the given port"
    (is (= 9090 (http-server/parse-port "9090"))))

  (testing "falls back to the default when unset or blank"
    (is (= 8080 (http-server/parse-port nil)))
    (is (= 8080 (http-server/parse-port ""))))

  (testing "rejects a value that is not a number"
    (is (thrown? NumberFormatException (http-server/parse-port "http")))))
