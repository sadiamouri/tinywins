package tinywins;

import java.util.ArrayList;

public class HabitManager {
    public static final int XP_PER_HABIT = 10;
    public static final int ALL_DONE_BONUS = 20;
    private static final int XP_PER_RANK = 800;
    private static final String[] RANK_NAMES = {
        "Bro Woke Up",
        "Bro Is Cooking Something",
        "Yay!!! Higher Level",
        "Main Character Energy",
        "Rahat Level Dedication"
    };

    private ArrayList<Habit> habits = new ArrayList<>();
    private int xp = 0;
    private int lastXpGained = 0;

    public boolean addHabit(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        habits.add(new Habit(name.trim()));
        return true;
    }

    public void deleteHabit(int index) {
        if (index >= 0 && index < habits.size()) {
            habits.remove(index);
        }
    }

    public boolean completeHabit(int index) {
        if (index < 0 || index >= habits.size()) {
            return false;
        }
        Habit habit = habits.get(index);
        if (habit.isCompleted()) {
            return false;
        }
        habit.markCompleted();
        lastXpGained = XP_PER_HABIT;
        if (getPendingCount() == 0) {
            lastXpGained += ALL_DONE_BONUS;
        }
        xp += lastXpGained;
        return true;
    }

    public ArrayList<Habit> getHabits() {
        return habits;
    }

    public int getTotalCount() {
        return habits.size();
    }

    public int getCompletedCount() {
        int count = 0;
        for (Habit habit : habits) {
            if (habit.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getPendingCount() {
        return getTotalCount() - getCompletedCount();
    }

    public int getXp() {
        return xp;
    }

    public int getLastXpGained() {
        return lastXpGained;
    }

    public int getRankIndex() {
        return Math.min(xp / XP_PER_RANK, RANK_NAMES.length - 1);
    }

    public String getRankName() {
        return RANK_NAMES[getRankIndex()];
    }

    public boolean isMaxRank() {
        return getRankIndex() == RANK_NAMES.length - 1;
    }

    public int getXpToNextRank() {
        return (getRankIndex() + 1) * XP_PER_RANK - xp;
    }

    public int getRankProgressPercent() {
        if (isMaxRank()) {
            return 100;
        }
        return (xp % XP_PER_RANK) * 100 / XP_PER_RANK;
    }
}