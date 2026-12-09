(ns app.core.view-test
  (:require [cljs.test :refer [deftest is]]
            [app.core.view :as view]))

(deftest done-through-title-shows-iso-date
  (is (= "Done-through: 2026-09-23" (view/done-through-title "2026-09-23"))))

(deftest done-through-title-shows-none-when-never-done
  (is (= "Done-through: none" (view/done-through-title nil))))
