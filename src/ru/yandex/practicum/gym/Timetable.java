package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final HashMap<DayOfWeek,Map<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        timetable.computeIfAbsent(trainingSession.getDayOfWeek(), day ->
                new TreeMap<>(Comparator.comparingInt(TimeOfDay::getHours)
                        .thenComparingInt(TimeOfDay::getMinutes)))
                .computeIfAbsent(trainingSession.getTimeOfDay(),time ->
                        new ArrayList<>()).add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        Map<TimeOfDay, List<TrainingSession>> sessions = timetable.get(dayOfWeek);

        if (sessions == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> result = new ArrayList<>();

        for (List<TrainingSession> trainingSessions : sessions.values()) {
            result.addAll(trainingSessions);
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        Map<TimeOfDay, List<TrainingSession>> sessions = timetable.get(dayOfWeek);
        if (sessions == null) {
            return Collections.emptyList();
        }
        return sessions.getOrDefault(timeOfDay, Collections.emptyList());
    }

    public Map<Coach, Integer> getCountByCoaches() {
        Map<Coach, Integer> coachCounts = new HashMap<>();

        for (Map<TimeOfDay, List<TrainingSession>> sessionsByTime : timetable.values()) {
            for (List<TrainingSession> sessions : sessionsByTime.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    coachCounts.put(coach, coachCounts.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<Map.Entry<Coach, Integer>> sortedCoaches = new ArrayList<>(coachCounts.entrySet());
        sortedCoaches.sort(Map.Entry.<Coach, Integer>comparingByValue().reversed());
        Map<Coach, Integer> result = new LinkedHashMap<>();

        for (Map.Entry<Coach, Integer> entry : sortedCoaches) {
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }
}
