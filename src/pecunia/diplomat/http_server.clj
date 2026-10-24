(ns pecunia.diplomat.http-server
  (:require [io.pedestal.http :as http]
            [io.pedestal.http.route :as route]))

(defn responde-hello
  [request]
  {:status  200
   :headers {"Content-Type" "text/plain; charset=utf-8"}
   :body    "Hello, World!"})

(def routes
  (route/expand-routes
   #{["/hello" :get responde-hello :route-name :hello-world]}))

(defn create-server
  []
  (http/create-server
   {::http/routes routes
    ::http/port   8080
    ::http/host   "0.0.0.0"
    ::http/type   :jetty}))

(defn start
  []
  (http/start (create-server)))
