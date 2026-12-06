(ns advent-of-code.y2026.d1.solution
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn get-container-ids []
  (-> "day-1-input.txt"
      io/resource
      slurp
      str/split-lines))

(defn count-by-id-and-sort-by-quantity-desc [container-ids]
  (->> container-ids
       frequencies
       (sort-by val >)))

(defn identify-the-three-most-common-ids [ids+quantities]
  (->> ids+quantities
       (take 3)
       (keys)))

(defn identify-the-three-least-common-ids [ids+quantities]
  (->> ids+quantities
       (take-last 3)
       (keys)))

(defn multiply-keys-just-because [three-most-common-ids]
  (reduce #(* %1 (parse-long %2)) 1 three-most-common-ids))

(defn -main []
  (let [container-ids (get-container-ids)
        ids+quantities (count-by-id-and-sort-by-quantity-desc container-ids)
        three-most-common-ids (identify-the-three-most-common-ids ids+quantities)
        three-least-common-ids (identify-the-three-least-common-ids ids+quantities)
        part-one-answer (multiply-keys-just-because three-most-common-ids)
        part-two-answer (multiply-keys-just-because three-least-common-ids)]
    (println "Part One Answer:" part-one-answer)
    (println "Part Two Answer:" part-two-answer)))

(-main)