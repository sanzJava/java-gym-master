package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession session = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        List<TrainingSession> monday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> tuesday = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        Assertions.assertEquals(1, monday.size());
        Assertions.assertEquals(session, monday.get(0));
        Assertions.assertTrue(tuesday.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group adult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Group child = new Group("Акробатика для детей", Age.CHILD, 60);

        TrainingSession adultSession = new TrainingSession(
                adult, coach, DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        TrainingSession mondaySession = new TrainingSession(
                child, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        TrainingSession thursdaySession = new TrainingSession(
                child, coach, DayOfWeek.THURSDAY, new TimeOfDay(13, 0));

        TrainingSession saturdaySession = new TrainingSession(
                child, coach, DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(adultSession);
        timetable.addNewTrainingSession(mondaySession);
        timetable.addNewTrainingSession(thursdaySession);
        timetable.addNewTrainingSession(saturdaySession);

        List<TrainingSession> monday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> thursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        List<TrainingSession> tuesday = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        Assertions.assertEquals(1, monday.size());

        Assertions.assertEquals(2, thursday.size());
        Assertions.assertEquals(thursdaySession, thursday.get(0));
        Assertions.assertEquals(adultSession, thursday.get(1));

        Assertions.assertTrue(tuesday.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession session = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        List<TrainingSession> at13 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        List<TrainingSession> at14 = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));

        Assertions.assertEquals(1, at13.size());
        Assertions.assertEquals(session, at13.get(0));
        Assertions.assertTrue(at14.isEmpty());
    }

    @Test
    void testMultipleSessionsAtSameTime() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Пётр", "Петрович");

        Group group1 = new Group("Акробатика", Age.CHILD, 60);
        Group group2 = new Group("Гимнастика", Age.CHILD, 60);

        TrainingSession session1 = new TrainingSession(
                group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        TrainingSession session2 = new TrainingSession(
                group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        List<TrainingSession> result =
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.contains(session1));
        Assertions.assertTrue(result.contains(session2));
    }

    @Test
    void testSessionsAreSeparatedByDays() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        TrainingSession mondaySession = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        TrainingSession wednesdaySession = new TrainingSession(
                group, coach, DayOfWeek.WEDNESDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(mondaySession);
        timetable.addNewTrainingSession(wednesdaySession);

        List<TrainingSession> monday = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> wednesday = timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY);

        Assertions.assertEquals(1, monday.size());
        Assertions.assertEquals(1, wednesday.size());

        Assertions.assertEquals(mondaySession, monday.get(0));
        Assertions.assertEquals(wednesdaySession, wednesday.get(0));
    }

    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<TrainingSession> result = timetable.getTrainingSessionsForDay(DayOfWeek.SUNDAY);

        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void testSessionsAreSortedByTime() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        TrainingSession evening = new TrainingSession(
                group, coach, DayOfWeek.FRIDAY, new TimeOfDay(20, 0));

        TrainingSession morning = new TrainingSession(
                group, coach, DayOfWeek.FRIDAY, new TimeOfDay(9, 0));

        TrainingSession afternoon = new TrainingSession(
                group, coach, DayOfWeek.FRIDAY, new TimeOfDay(15, 30));

        timetable.addNewTrainingSession(evening);
        timetable.addNewTrainingSession(morning);
        timetable.addNewTrainingSession(afternoon);

        List<TrainingSession> result = timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);

        Assertions.assertEquals(3, result.size());

        Assertions.assertEquals(morning, result.get(0));
        Assertions.assertEquals(afternoon, result.get(1));
        Assertions.assertEquals(evening, result.get(2));
    }

    @Test
    void testNoSessionsAtSpecificTime() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        TrainingSession session = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session);

        List<TrainingSession> result = timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY, new TimeOfDay(18, 0));

        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Йога", Age.ADULT, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));

        Map<Coach, Integer> result = timetable.getCountByCoaches();

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(3, result.get(coach));
    }

    @Test
    public void testGetCountByCoachesMultipleCoaches() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Пётр", "Петрович");
        Coach coach3 = new Coach("Сидоров", "Сидор", "Сидорович");

        Group group = new Group("Йога", Age.ADULT, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach1, DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach1, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach2, DayOfWeek.THURSDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach2, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach3, DayOfWeek.SATURDAY, new TimeOfDay(10, 0)));

        Map<Coach, Integer> result = timetable.getCountByCoaches();

        Assertions.assertEquals(3, result.size());

        List<Integer> counts = new ArrayList<>(result.values());

        Assertions.assertEquals(List.of(3, 2, 1), counts);
    }

    @Test
    public void testGetCountByCoachesDifferentInstancesOfSameCoach() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Иванов", "Иван", "Иванович");

        Group group = new Group("Йога", Age.ADULT, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group, coach1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(
                group, coach2, DayOfWeek.TUESDAY, new TimeOfDay(10, 0)));

        Map<Coach, Integer> result = timetable.getCountByCoaches();

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(2, result.get(coach1));
    }
}
