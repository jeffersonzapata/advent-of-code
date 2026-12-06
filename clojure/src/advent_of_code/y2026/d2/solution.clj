(ns advent-of-code.y2026.d2.solution
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn get-robot-program []
  (-> "day-2-input.txt"
      io/resource
      slurp
      str/trim-newline
      seq))

(def waypoints+positions {:r 1 :o 2 :y 3 :g 4 :b 5 :v 6})
(def waypoints-length (count waypoints+positions))
(def initial-waypoint \r)

(defn get-waypoint-position [waypoint]
  ((->> waypoint str keyword) waypoints+positions))

(defn get-distance-between-waypoints [current-waypoint next-waypoint]
  (let [current-position (get-waypoint-position current-waypoint)
        next-position (get-waypoint-position next-waypoint)]
    (if (< current-position next-position)
      (- next-position current-position)
      (- (+ next-position waypoints-length) current-position))))

(defn get-total-distance [robot-program]
  (loop [previous-waypoint initial-waypoint
         remaining-program robot-program
         total-distance 0]
    (if (empty? remaining-program)
      total-distance
      (let [current-waypoint (first remaining-program)
            new-remaining-program (rest remaining-program)
            distance (get-distance-between-waypoints previous-waypoint current-waypoint)]
        (recur current-waypoint new-remaining-program (+ total-distance distance))))))

(defn waypoints-distance [w1]
  (let [waypoint1-position (get-waypoint-position w1)]
    (if (= initial-waypoint w1)
      (+ waypoint1-position waypoints-length)
      waypoint1-position)))

(defn rearrange-program-by-distance-desc [robot-program]
  (sort-by waypoints-distance > robot-program))

(def test-program (seq "obbvb"))

(def test-program-2 (seq "vrvbvg"))

(defn -main []
  (let [robot-program (get-robot-program)
        test-total-distance (get-total-distance test-program)
        part-one-answer (get-total-distance robot-program)
        rearranged-test-program (rearrange-program-by-distance-desc test-program-2)
        rearranged-test-total-distance (get-total-distance rearranged-test-program)
        rearranged-program (rearrange-program-by-distance-desc robot-program)
        part-two-answer (get-total-distance rearranged-program)]
    (println "Total distance program test:" test-total-distance)
    (println "Part One Answer:" part-one-answer)
    (println "Total distance for test-program:" rearranged-test-total-distance)
    (println "Part Two Answer:" part-two-answer)))

(-main)