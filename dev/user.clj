;; Loaded into every dev REPL so that `inspect` is available from `user`.
#_{:clj-kondo/ignore [:unused-namespace :unused-referred-var]}
(ns user
  (:require [pecunia.dev :refer [inspect]]))
