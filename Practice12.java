package semester1.practice11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Practice11 {

    public static void main(String[] args) {
        task1();  task2();  task3();  task4();  task5(); task6();  task7();  task8();  task9();  task10(); task11(); task12(); task13(); task14(); task15(); task16(); task17(); task18(); task19(); task20();
        task21(); task22(); task23(); task24(); task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32(); task33(); task34(); task35(); task36(); task37(); task38(); task39(); task40();
    }

    static void task1() {
        System.out.println("Завдання 1");
        Set<String> langs = new HashSet<>();
        String[] names = {"Java", "Python", "C++", "Java", "Kotlin", "Python"};
        for (int i = 0; i < names.length; i++) {
            System.out.println("add(\"" + names[i] + "\") -> " + langs.add(names[i]));
        }
        System.out.println("Розмір множини: " + langs.size());
        System.out.println("Містить Java: " + langs.contains("Java"));
        System.out.println("Містить Rust: " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Після видалення C++: " + langs);
    }

    static void task2() {
        System.out.println("Завдання 2");
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();
        for (int i = 0; i < cities.length; i++) {
            hashSet.add(cities[i]);
            linkedHashSet.add(cities[i]);
            treeSet.add(cities[i]);
        }
        System.out.println("HashSet:       " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet:       " + treeSet);
    }

    static void task3() {
        System.out.println("Завдання 3");
        List<String> rawLogs = new ArrayList<>(Arrays.asList(
                "192.168.1.10", "10.0.0.5", "192.168.1.10", "172.16.0.9", "10.0.0.5", "192.168.1.77",
                "192.168.1.10", "8.8.8.8", "172.16.0.9", "1.1.1.1", "192.168.1.77", "9.9.9.9"));
        List<String> cleaned = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size() + " записів");
        System.out.println("Після: " + cleaned.size() + " записів");
        System.out.println("Відкинуто дублікатів: " + (rawLogs.size() - cleaned.size()));
        System.out.println("Унікальні IP у порядку появи: " + cleaned);
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    static void task4() {
        System.out.println("Завдання 4");
        List<String> withDuplicate = new ArrayList<>(Arrays.asList("CH-1001", "CH-1002", "CH-1003", "CH-1002", "CH-1004", "CH-1001"));
        List<String> allUnique = new ArrayList<>(Arrays.asList("CH-2001", "CH-2002", "CH-2003", "CH-2004"));
        System.out.println("Чеки: " + withDuplicate);
        System.out.println("Перший дублікат: " + findFirstDuplicate(withDuplicate));
        System.out.println("Чеки: " + allUnique);
        System.out.println("Перший дублікат: " + findFirstDuplicate(allUnique));
    }

    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < ids.size(); i++) {
            String id = ids.get(i);
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }

    static void task5() {
        System.out.println("Завдання 5");
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String cleaned = text.replaceAll("[^\\p{L}\\p{N}\\s]", "").toLowerCase();
        String[] words = cleaned.split("\\s+");
        TreeSet<String> uniqueWords = new TreeSet<>();
        for (int i = 0; i < words.length; i++) {
            uniqueWords.add(words[i]);
        }
        int totalWords = words.length;
        int uniqueCount = uniqueWords.size();
        double diversityPercent = (double) uniqueCount / totalWords * 100;
        System.out.println("Текст після очищення: " + cleaned);
        System.out.println("Усього слів: " + totalWords);
        System.out.println("Унікальних слів: " + uniqueCount);
        System.out.println("Унікальні слова: " + uniqueWords);
        System.out.println("Перше за алфавітом: " + uniqueWords.first());
        System.out.println("Останнє за алфавітом: " + uniqueWords.last());
        System.out.printf(Locale.US, "Лексичне різноманіття: %.2f%%%n", diversityPercent);
    }

    static void task6() {
        System.out.println("Завдання 6");
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        boolean hashFirst = hashSet.add(null);
        boolean hashSecond = hashSet.add(null);
        boolean linkedFirst = linkedHashSet.add(null);
        boolean linkedSecond = linkedHashSet.add(null);
        System.out.println("HashSet: перший null -> " + hashFirst + ", другий null -> " + hashSecond + ", розмір = " + hashSet.size());
        System.out.println("LinkedHashSet: перший null -> " + linkedFirst + ", другий null -> " + linkedSecond + ", розмір = " + linkedHashSet.size());
        Set<String> treeSet = new TreeSet<>();
        try {
            treeSet.add(null);
            System.out.println("TreeSet прийняв null (так бути не повинно)");
        } catch (NullPointerException e) {
            System.out.println("TreeSet не приймає null: кинуто NullPointerException");
        }
        Set<String> activeCodes = new HashSet<>();
        String[] attempts = {"spring10", "SPRING10", null, "   ", "welcome5", " Welcome5 "};
        for (int i = 0; i < attempts.length; i++) {
            System.out.println("Реєстрація [" + attempts[i] + "]: " + registerPromoCode(activeCodes, attempts[i]));
        }
        System.out.println("Активні промокоди: " + new TreeSet<>(activeCodes));
    }

    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase());
    }

    static void task7() {
        System.out.println("Завдання 7");
        TreeSet<Double> temperatures = new TreeSet<>(Arrays.asList(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("Усі виміри: " + temperatures);
        System.out.println("Мінімальна температура: " + temperatures.first() + " °C");
        System.out.println("Максимальна температура: " + temperatures.last() + " °C");
        System.out.println("Нижче 20 °C: " + temperatures.headSet(20.0));
        System.out.println("Від 25 °C і вище: " + temperatures.tailSet(25.0));
        System.out.println("Комфортний діапазон [15; 32): " + temperatures.subSet(15.0, 32.0));
        System.out.println("Найближчий вимір знизу до 20.0 (floor): " + temperatures.floor(20.0));
        System.out.println("Найближчий вимір зверху до 20.0 (ceiling): " + temperatures.ceiling(20.0));
    }

    static void task8() {
        System.out.println("Завдання 8");
        int elementsCount = 100000;
        int queriesPerGroup = 5000;
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < elementsCount; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }
        int foundInList = 0;
        long listStart = System.nanoTime();
        for (int q = 0; q < queriesPerGroup; q++) {
            if (arrayList.contains(90000 + q)) {
                foundInList++;
            }
        }
        for (int q = 0; q < queriesPerGroup; q++) {
            if (arrayList.contains(100000 + q)) {
                foundInList++;
            }
        }
        long listNanos = System.nanoTime() - listStart;
        int foundInSet = 0;
        long setStart = System.nanoTime();
        for (int q = 0; q < queriesPerGroup; q++) {
            if (hashSet.contains(90000 + q)) {
                foundInSet++;
            }
        }
        for (int q = 0; q < queriesPerGroup; q++) {
            if (hashSet.contains(100000 + q)) {
                foundInSet++;
            }
        }
        long setNanos = System.nanoTime() - setStart;
        System.out.println("Запитів contains(): " + (queriesPerGroup * 2));
        System.out.println("Знайдено в ArrayList: " + foundInList + ", знайдено в HashSet: " + foundInSet);
        System.out.printf(Locale.US, "ArrayList: %.3f мс%n", listNanos / 1_000_000.0);
        System.out.printf(Locale.US, "HashSet:   %.3f мс%n", setNanos / 1_000_000.0);
        System.out.printf(Locale.US, "HashSet швидший у %.1f раза%n", (double) listNanos / Math.max(setNanos, 1));
    }

    static void task9() {
        System.out.println("Завдання 9");
        Set<Integer> a = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> b = new TreeSet<>(Arrays.asList(4, 5, 6, 7, 8));
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println("A ∪ B = " + SetMathUtils.union(a, b));
        System.out.println("A ∩ B = " + SetMathUtils.intersection(a, b));
        System.out.println("A \\ B = " + SetMathUtils.difference(a, b));
        System.out.println("B \\ A = " + SetMathUtils.difference(b, a));
        System.out.println("A △ B = " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("A після операцій: " + a);
        System.out.println("B після операцій: " + b);
    }

    static void task10() {
        System.out.println("Завдання 10");
        Set<String> vacancy = new TreeSet<>(Arrays.asList("Java", "SQL", "Git", "Docker", "Spring"));
        Set<String> candidate1 = new TreeSet<>(Arrays.asList("Java", "SQL", "Git", "Python"));
        Set<String> candidate2 = new TreeSet<>(Arrays.asList("Java", "SQL", "Git", "Docker", "Spring"));
        Set<String> candidate3 = new TreeSet<>(Arrays.asList("Python", "SQL"));
        System.out.println("Вимоги вакансії: " + vacancy);
        printJaccardReport("Кандидат 1", candidate1, vacancy);
        printJaccardReport("Кандидат 2", candidate2, vacancy);
        printJaccardReport("Кандидат 3", candidate3, vacancy);
        System.out.println("Для двох порожніх множин J = " + jaccard(new HashSet<String>(), new HashSet<String>()));
    }

    static double jaccard(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) {
            return 1.0;
        }
        int intersectionSize = SetMathUtils.intersection(a, b).size();
        int unionSize = SetMathUtils.union(a, b).size();
        return (double) intersectionSize / unionSize;
    }

    static void printJaccardReport(String name, Set<String> candidate, Set<String> vacancy) {
        double percent = jaccard(candidate, vacancy) * 100;
        System.out.printf(Locale.US, "%s %s: збіг %.2f%%, не вистачає %s%n",
                name, candidate, percent, SetMathUtils.difference(vacancy, candidate));
    }

    static void task11() {
        System.out.println("Завдання 11");
        Set<String> required = new TreeSet<>(Arrays.asList("READ", "WRITE", "EXPORT"));
        Set<String> fullAccess = new TreeSet<>(Arrays.asList("READ", "WRITE", "EXPORT", "DELETE"));
        Set<String> partialAccess = new TreeSet<>(Arrays.asList("READ"));
        Set<String> noRequirements = new TreeSet<>();
        System.out.println("Сценарій 1 (повний доступ): " + hasAccess(fullAccess, required)
                + ", бракує " + getMissingPermissions(fullAccess, required));
        System.out.println("Сценарій 2 (часткова нестача): " + hasAccess(partialAccess, required)
                + ", бракує " + getMissingPermissions(partialAccess, required));
        System.out.println("Сценарій 3 (порожні вимоги): " + hasAccess(partialAccess, noRequirements)
                + ", бракує " + getMissingPermissions(partialAccess, noRequirements));
    }

    static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    static void task12() {
        System.out.println("Завдання 12");
        int[][] coords = {{0, 0}, {3, 4}, {0, 0}, {3, 4}};
        Set<BrokenPoint2D> brokenSet = new HashSet<>();
        Set<ValidPoint2D> validSet = new HashSet<>();
        for (int i = 0; i < coords.length; i++) {
            brokenSet.add(new BrokenPoint2D(coords[i][0], coords[i][1]));
            validSet.add(new ValidPoint2D(coords[i][0], coords[i][1]));
        }
        System.out.println("HashSet<BrokenPoint2D>, розмір: " + brokenSet.size() + " (дублікати пролізли)");
        System.out.println("HashSet<ValidPoint2D>, розмір: " + validSet.size() + " (дублікати відхилено)");
        System.out.println("Broken contains (3; 4): " + brokenSet.contains(new BrokenPoint2D(3, 4)));
        System.out.println("Valid contains (3; 4): " + validSet.contains(new ValidPoint2D(3, 4)));
    }

    static void task13() {
        System.out.println("Завдання 13");
        Set<StudentRecord> registry = new HashSet<>();
        StudentRecord[] records = {
                new StudentRecord("KB-101", "Олена Шевченко", 92.5),
                new StudentRecord("KB-102", "Іван Мельник", 78.0),
                new StudentRecord("KB-103", "Марія Коваль", 95.3),
                new StudentRecord("KB-101", "Олена Шевченко-Бойко", 60.0),
                new StudentRecord("KB-104", "Тарас Бондар", 88.1)
        };
        for (int i = 0; i < records.length; i++) {
            System.out.println("Додавання " + records[i].getStudentId() + " (" + records[i].getFullName() + "): " + registry.add(records[i]));
        }
        System.out.println("Розмір реєстру: " + registry.size());
        System.out.println("Містить KB-102: " + registry.contains(new StudentRecord("KB-102", "Хтось інший", 0)));
        System.out.println("Містить KB-999: " + registry.contains(new StudentRecord("KB-999", "Невідомий", 0)));
    }

    static void task14() {
        System.out.println("Завдання 14");
        Set<MutableTag> set = new HashSet<>();
        MutableTag tag = new MutableTag("java");
        set.add(tag);
        System.out.println("Перед зміною: contains = " + set.contains(tag) + ", size = " + set.size());
        tag.setLabel("kotlin");
        System.out.println("Після зміни label: contains = " + set.contains(tag));
        System.out.println("Після зміни label: remove = " + set.remove(tag));
        System.out.println("Після зміни label: size = " + set.size() + " (об'єкт «загубився» в хеш-таблиці)");
        System.out.println("Вміст множини при обході: " + set);
        Set<MutableTag> safeSet = new HashSet<>();
        MutableTag safeTag = new MutableTag("java");
        safeSet.add(safeTag);
        safeSet.remove(safeTag);
        safeTag.setLabel("kotlin");
        safeSet.add(safeTag);
        System.out.println("Безпечне оновлення (remove -> зміна -> add): contains = " + safeSet.contains(safeTag)
                + ", size = " + safeSet.size());
    }

    static void task15() {
        System.out.println("Завдання 15");
        ServerNode[] nodes = {
                new ServerNode("srv-eu-1", 25, 0.45),
                new ServerNode("srv-us-1", 80, 0.72),
                new ServerNode("srv-as-1", 25, 0.91),
                new ServerNode("srv-eu-2", 40, 0.30),
                new ServerNode("srv-us-2", 80, 0.55),
                new ServerNode("srv-as-2", 120, 0.15)
        };
        Set<ServerNode> byPing = new TreeSet<>();
        Set<ServerNode> byLoad = new TreeSet<>(new ServerLoadComparator());
        for (int i = 0; i < nodes.length; i++) {
            byPing.add(nodes[i]);
            byLoad.add(nodes[i]);
        }
        System.out.println("Рейтинг за пінгом (Comparable):");
        int place = 1;
        Iterator<ServerNode> pingIt = byPing.iterator();
        while (pingIt.hasNext()) {
            System.out.println(place + ". " + pingIt.next());
            place++;
        }
        System.out.println("Рейтинг за навантаженням CPU (Comparator, спадання):");
        place = 1;
        Iterator<ServerNode> loadIt = byLoad.iterator();
        while (loadIt.hasNext()) {
            System.out.println(place + ". " + loadIt.next());
            place++;
        }
    }

    static void task16() {
        System.out.println("Завдання 16");
        int[][] raw = {{1, 0}, {0, 1}, {1, 0}, {-1, 0}, {2, 2}, {-2, 2}, {0, 0}, {0, 1}, {3, 0}, {0, -3}};
        Set<IntVector2D> uniqueSet = new LinkedHashSet<>();
        for (int i = 0; i < raw.length; i++) {
            uniqueSet.add(new IntVector2D(raw[i][0], raw[i][1]));
        }
        System.out.println("Векторів на вході: " + raw.length + ", унікальних: " + uniqueSet.size());
        System.out.println("Унікальні вектори: " + uniqueSet);
        List<IntVector2D> vectors = new ArrayList<>(uniqueSet);
        int pairsCount = 0;
        for (int i = 0; i < vectors.size(); i++) {
            for (int j = i + 1; j < vectors.size(); j++) {
                IntVector2D u = vectors.get(i);
                IntVector2D v = vectors.get(j);
                if (!u.isZero() && !v.isZero() && u.dotProduct(v) == 0) {
                    pairsCount++;
                    System.out.printf(Locale.US, "Пара %d: %s і %s (|u| = %.2f, |v| = %.2f)%n",
                            pairsCount, u, v, u.norm(), v.norm());
                }
            }
        }
        System.out.println("Перпендикулярних пар: " + pairsCount);
    }

    static void task17() {
        System.out.println("Завдання 17");
        String[] planets = {"Меркурій", "Венера", "Земля", "Марс", "Юпітер", "Сатурн", "Уран", "Нептун"};
        List<String> planetsList = new ArrayList<>(Arrays.asList(planets));
        Set<String> planetsHashSet = new HashSet<>(planetsList);
        Set<String> planetsLinkedSet = new LinkedHashSet<>(planetsList);
        Set<String> planetsTreeSet = new TreeSet<>(planetsList);
        printViaIterator(planetsList, "ArrayList");
        printViaIterator(planetsHashSet, "HashSet");
        printViaIterator(planetsLinkedSet, "LinkedHashSet");
        printViaIterator(planetsTreeSet, "TreeSet");
    }

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println("--- " + title + " ---");
        Iterator<T> it = collection.iterator();
        int number = 1;
        while (it.hasNext()) {
            T item = it.next();
            System.out.println(number + ". " + item);
            number++;
        }
    }

    static void task18() {
        System.out.println("Завдання 18");
        List<Integer> original = List.of(10, 15, 22, 33, 40, 55, 60);
        List<Integer> numbers = new ArrayList<>(original);
        System.out.println("Початковий список: " + numbers);
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException: список змінили напряму під час for-each");
            System.out.println("Список після невдалої спроби: " + numbers);
        }
        List<Integer> fresh = new ArrayList<>(original);
        Iterator<Integer> it = fresh.iterator();
        while (it.hasNext()) {
            Integer current = it.next();
            if (current % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Через Iterator.remove(): " + fresh);
    }

    static void task19() {
        System.out.println("Завдання 19");
        Set<UserSession> activeSessions = new LinkedHashSet<>();
        int[] idleTimes = {2, 15, 45, 120, 8, 61, 30};
        for (int i = 0; i < idleTimes.length; i++) {
            activeSessions.add(new UserSession("tok-" + (100 + i), idleTimes[i]));
        }
        System.out.println("Активних сесій: " + activeSessions.size());
        Iterator<UserSession> sessionIt = activeSessions.iterator();
        while (sessionIt.hasNext()) {
            System.out.println(sessionIt.next());
        }
        int removed = purgeExpiredSessions(activeSessions, 30);
        System.out.println("Видалено прострочених сесій (простій > 30 хв): " + removed);
        System.out.println("Залишилось: " + activeSessions);
    }

    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removedCount = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            UserSession session = it.next();
            if (session.getIdleMinutes() > maxIdleMinutes) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    static void task20() {
        System.out.println("Завдання 20");
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Маршрут туди:");
        while (lit.hasNext()) {
            String station = lit.next();
            System.out.println(lit.previousIndex() + ". " + station);
        }
        System.out.println("Маршрут назад:");
        while (lit.hasPrevious()) {
            String station = lit.previous();
            System.out.println(lit.nextIndex() + ". " + station);
        }
    }

    static void task21() {
        System.out.println("Завдання 21");
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        System.out.println("До: " + commands);
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String command = lit.next();
            if (command.equals("ERROR_TEMP")) {
                lit.set("RETRY");
            } else if (command.equals("LOAD")) {
                lit.add("VALIDATE");
            }
        }
        System.out.println("Після: " + commands);
        System.out.println("Порядок правильний: " + commands.equals(List.of("START", "LOAD", "VALIDATE", "RETRY", "PROCESS", "STOP")));
    }

    static void task22() {
        System.out.println("Завдання 22");
        List<Double> sensorReadings = new ArrayList<>(Arrays.asList(
                23.5, 45.0, Double.NaN, 67.2, -5.0, 88.8, 101.5, 12.0, 99.9, Double.NaN, 150.0, 34.5));
        List<Double> forIterator = new ArrayList<>(sensorReadings);
        List<Double> forRemoveIf = new ArrayList<>(sensorReadings);
        System.out.println("Сирі дані: " + sensorReadings);
        int removedByIterator = cleanWithIterator(forIterator);
        int removedByRemoveIf = cleanWithRemoveIf(forRemoveIf);
        System.out.println("Iterator: видалено " + removedByIterator + ", результат " + forIterator);
        System.out.println("removeIf: видалено " + removedByRemoveIf + ", результат " + forRemoveIf);
        System.out.println("Результати однакові: " + forIterator.equals(forRemoveIf));
        double sum = 0;
        for (int i = 0; i < forIterator.size(); i++) {
            sum += forIterator.get(i);
        }
        System.out.printf(Locale.US, "Середнє арифметичне валідних показників: %.4f%n", sum / forIterator.size());
    }

    static int cleanWithIterator(List<Double> data) {
        int removedCount = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double value = it.next();
            if (value == null || Double.isNaN(value) || value < 0 || value > 100.0) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    static int cleanWithRemoveIf(List<Double> data) {
        int sizeBefore = data.size();
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        return sizeBefore - data.size();
    }

    static void task23() {
        System.out.println("Завдання 23");
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        System.out.println("До: " + tags);
        int removed = removeDuplicatesInPlace(tags);
        System.out.println("Видалено дублікатів: " + removed);
        System.out.println("Після (перша поява збережена): " + tags);
    }

    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int removedCount = 0;
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    static void task24() {
        System.out.println("Завдання 24");
        List<Integer> a = List.of(1, 4, 7, 12, 20);
        List<Integer> b = List.of(2, 4, 9, 12, 15, 25);
        System.out.println("Список a: " + a);
        System.out.println("Список b: " + b);
        System.out.println("Злиття без дублікатів: " + mergeSortedNoDuplicates(a, b));
    }

    static List<Integer> mergeSortedNoDuplicates(List<Integer> a, List<Integer> b) {
        Iterator<Integer> itA = a.iterator();
        Iterator<Integer> itB = b.iterator();
        Integer currentA = itA.hasNext() ? itA.next() : null;
        Integer currentB = itB.hasNext() ? itB.next() : null;
        List<Integer> result = new ArrayList<>();
        Integer lastAdded = null;
        while (currentA != null || currentB != null) {
            Integer smallest;
            if (currentA == null) {
                smallest = currentB;
            } else if (currentB == null) {
                smallest = currentA;
            } else if (currentA <= currentB) {
                smallest = currentA;
            } else {
                smallest = currentB;
            }
            if (lastAdded == null || !lastAdded.equals(smallest)) {
                result.add(smallest);
                lastAdded = smallest;
            }
            if (currentA != null && currentA.equals(smallest)) {
                currentA = itA.hasNext() ? itA.next() : null;
            }
            if (currentB != null && currentB.equals(smallest)) {
                currentB = itB.hasNext() ? itB.next() : null;
            }
        }
        return result;
    }

    static void task25() {
        System.out.println("Завдання 25");
        ArithmeticProgression progression = new ArithmeticProgression(3.0, 2.5, 10);
        double progressionSum = 0;
        System.out.print("Члени прогресії:");
        for (double term : progression) {
            System.out.print(" " + term);
            progressionSum += term;
        }
        System.out.println();
        double formulaSum = progression.getCount() * (2 * progression.getFirst() + (progression.getCount() - 1) * progression.getStep()) / 2;
        System.out.printf(Locale.US, "Сума обходом: %.4f%n", progressionSum);
        System.out.printf(Locale.US, "Сума за формулою: %.4f%n", formulaSum);
        System.out.println("Суми збігаються: " + (Math.abs(progressionSum - formulaSum) < 1e-9));
        ArithmeticProgression broken = new ArithmeticProgression(1, 1, -5);
        System.out.println("Прогресія з count = -5 має членів: " + broken.getCount());
    }

    static void task26() {
        System.out.println("Завдання 26");
        Playlist playlist = new Playlist("Ранкова пробіжка");
        System.out.println("Stay: " + playlist.addSong(new Song("Stay", "Kygo", 210)));
        System.out.println("Runaway: " + playlist.addSong(new Song("Runaway", "Aurora", 249)));
        System.out.println("Lose Yourself: " + playlist.addSong(new Song("Lose Yourself", "Eminem", 326)));
        System.out.println("Stay (дублікат): " + playlist.addSong(new Song("Stay", "Kygo", 215)));
        int totalSeconds = 0;
        for (Song song : playlist) {
            System.out.println(song);
            totalSeconds += song.getDurationSec();
        }
        System.out.println("Загальна тривалість: " + totalSeconds / 60 + " хв " + totalSeconds % 60 + " с");
        Set<Song> copy = playlist.getTracksCopy();
        copy.clear();
        System.out.println("Після clear() на копії треків у плейлисті: " + playlist.size());
        try {
            Iterator<Song> it = playlist.iterator();
            it.next();
            it.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("it.remove() на плейлисті заборонено (UnsupportedOperationException)");
        }
        System.out.println(playlist);
    }

    static void task27() {
        System.out.println("Завдання 27");
        List<AbstractShape> shapes = new ArrayList<>();
        shapes.add(new Circle("Мале коло", 1.5));
        shapes.add(new Circle("Велике коло", 3.0));
        shapes.add(new Rectangle("Тонкий прямокутник", 2.0, 3.0));
        shapes.add(new Rectangle("Широкий прямокутник", 5.0, 4.0));
        shapes.add(new FixedStampSquare("Штамп 4x4", 4.0));
        shapes.add(new FixedStampSquare("Штамп 3x3", 3.0));
        System.out.println("До фільтрації:");
        for (int i = 0; i < shapes.size(); i++) {
            System.out.println(shapes.get(i));
        }
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            AbstractShape shape = it.next();
            if (shape.area() < 15.0) {
                System.out.println("Видалено (площа < 15): " + shape.getName());
                it.remove();
            }
        }
        for (int i = 0; i < shapes.size(); i++) {
            AbstractShape shape = shapes.get(i);
            if (shape instanceof Scalable sc) {
                sc.scale(1.5);
            } else {
                System.out.println(shape.getName() + " не масштабується (не реалізує Scalable)");
            }
        }
        System.out.println("Після масштабування:");
        for (int i = 0; i < shapes.size(); i++) {
            System.out.println(shapes.get(i));
        }
    }

    static void task28() {
        System.out.println("Завдання 28");
        Set<FinancialAsset> portfolio = new LinkedHashSet<>();
        System.out.println("UA-OVDP-27: " + portfolio.add(new GovernmentBond("UA-OVDP-27", 50000, 14.0)));
        System.out.println("US-TBILL: " + portfolio.add(new GovernmentBond("US-TBILL", 30000, 4.2)));
        System.out.println("NVDA: " + portfolio.add(new TechStock("NVDA", 30000, 12.0)));
        System.out.println("AAPL: " + portfolio.add(new TechStock("AAPL", 20000, 8.0)));
        System.out.println("TSLA: " + portfolio.add(new TechStock("TSLA", 10000, 3.5)));
        System.out.println("NVDA (дублікат за тікером): " + portfolio.add(new TechStock("NVDA", 15000, 15.0)));
        System.out.println("Активів у портфелі: " + portfolio.size());
        Iterator<FinancialAsset> it = portfolio.iterator();
        while (it.hasNext()) {
            FinancialAsset asset = it.next();
            if (asset.annualYieldPercent() < 5.0) {
                System.out.println("Видалено (дохідність < 5%): " + asset);
                it.remove();
            }
        }
        double totalProfit = 0;
        it = portfolio.iterator();
        while (it.hasNext()) {
            FinancialAsset asset = it.next();
            System.out.println(asset);
            totalProfit += asset.calculateAnnualProfit();
        }
        System.out.printf(Locale.US, "Сумарний річний прибуток портфеля: %.2f%n", totalProfit);
    }

    static void task29() {
        System.out.println("Завдання 29");
        Set<Integer> primes = new TreeSet<>();
        System.out.print("Прості числа до 100:");
        for (int p : new PrimeNumberGenerator(100)) {
            System.out.print(" " + p);
            primes.add(p);
        }
        System.out.println();
        System.out.println("Кількість простих чисел: " + primes.size());
        int goldbachTarget = 84;
        int pairsFound = 0;
        Iterator<Integer> primeIt = primes.iterator();
        while (primeIt.hasNext()) {
            int p1 = primeIt.next();
            int p2 = goldbachTarget - p1;
            if (p1 <= p2 && primes.contains(p2)) {
                System.out.println(goldbachTarget + " = " + p1 + " + " + p2);
                pairsFound++;
            }
        }
        System.out.println("Гіпотеза Гольдбаха для " + goldbachTarget + " підтверджена: " + (pairsFound > 0)
                + " (знайдено пар: " + pairsFound + ")");
    }

    static void task30() {
        System.out.println("Завдання 30");
        List<StudentRecord> students = new ArrayList<>();
        students.add(new StudentRecord("KB-201", "Олена Шевченко", 95.5));
        students.add(new StudentRecord("KB-202", "Іван Мельник", 78.0));
        students.add(new StudentRecord("KB-203", "Марія Коваль", 91.2));
        students.add(new StudentRecord("KB-204", "Тарас Бондар", 89.9));
        students.add(new StudentRecord("KB-205", "Софія Гнатюк", 90.0));
        FilteredIterator<StudentRecord> goodStudents = new FilteredIterator<>(students.iterator(), new HighGpaFilter(90.0));
        System.out.println("Студенти з gpa >= 90:");
        while (goodStudents.hasNext()) {
            System.out.println(goodStudents.next());
        }
        Set<Integer> numbers = new TreeSet<>();
        for (int i = 1; i <= 50; i++) {
            numbers.add(i);
        }
        FilteredIterator<Integer> multiplesOfSeven = new FilteredIterator<>(numbers.iterator(), new MultipleOfFilter(7));
        System.out.print("Числа від 1 до 50, кратні 7:");
        while (multiplesOfSeven.hasNext()) {
            System.out.print(" " + multiplesOfSeven.next());
        }
        System.out.println();
    }

    static void task31() {
        System.out.println("Завдання 31");
        List<Book> rawBooks = new ArrayList<>();
        rawBooks.add(new Book("978-1", "Clean Code", 2008));
        rawBooks.add(new Book("978-2", "Effective Java", 2018));
        rawBooks.add(new Book("978-3", "Java Concurrency in Practice", 2006));
        rawBooks.add(new Book("978-2", "Effective Java", 2018));
        rawBooks.add(new Book("978-4", "Head First Java", 2022));
        rawBooks.add(new Book("978-5", "Refactoring", 2018));
        rawBooks.add(new Book("978-1", "Clean Code", 2008));
        rawBooks.add(new Book("978-6", "Modern Java in Action", 2019));
        Set<Book> uniqueBooks = new HashSet<>(rawBooks);
        System.out.println("Книг на вході: " + rawBooks.size() + ", унікальних за ISBN: " + uniqueBooks.size());
        Set<Book> sortedBooks = new TreeSet<>(new BookYearDescComparator());
        sortedBooks.addAll(uniqueBooks);
        System.out.println("Каталог за роком (спадання):");
        Iterator<Book> it = sortedBooks.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        it = sortedBooks.iterator();
        while (it.hasNext()) {
            Book book = it.next();
            if (book.getYear() < 2015) {
                System.out.println("Видалено (старіша за 2015): " + book.getTitle());
                it.remove();
            }
        }
        System.out.println("Каталог після очищення:");
        it = sortedBooks.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    static void task32() {
        System.out.println("Завдання 32");
        SmartHomeHub hub = new SmartHomeHub();
        System.out.println("T-01: " + hub.addSensor(new TempSensor("T-01", true)));
        System.out.println("T-02: " + hub.addSensor(new TempSensor("T-02", false)));
        System.out.println("M-01: " + hub.addSensor(new MotionSensor("M-01", true)));
        System.out.println("M-02: " + hub.addSensor(new MotionSensor("M-02", false)));
        System.out.println("S-01: " + hub.addSensor(new SmokeSensor("S-01", true)));
        System.out.println("T-01 (дублікат): " + hub.addSensor(new TempSensor("T-01", true)));
        System.out.println("Датчиків у хабі: " + hub.size());
        int removed = hub.removeOfflineSensors();
        System.out.println("Видалено неактивних датчиків: " + removed);
        int calibrated = hub.calibrateAllSupported();
        System.out.println("Відкалібровано датчиків: " + calibrated);
        Iterator<AbstractSensor> sensorIt = hub.iterator();
        while (sensorIt.hasNext()) {
            System.out.println(sensorIt.next());
        }
    }

    static void task33() {
        System.out.println("Завдання 33");
        Set<String> alexFriends = new TreeSet<>(Arrays.asList("Maria", "Bohdan"));
        Set<String> mariaFriends = new TreeSet<>(Arrays.asList("Alex", "Bohdan", "Olena"));
        Set<String> bohdanFriends = new TreeSet<>(Arrays.asList("Alex", "Maria"));
        Set<String> olenaFriends = new TreeSet<>(Arrays.asList("Maria"));
        System.out.println("Спільні друзі Alex і Bohdan: " + mutualFriends(alexFriends, bohdanFriends));
        System.out.println("Спільні друзі Maria і Bohdan: " + mutualFriends(mariaFriends, bohdanFriends));
        System.out.println("Спільні друзі Alex і Olena: " + mutualFriends(alexFriends, olenaFriends));
        Set<String> friendsOfFriends = SetMathUtils.union(mariaFriends, bohdanFriends);
        Set<String> suggestions = suggestedFriends("Alex", alexFriends, friendsOfFriends);
        System.out.println("Можливо, ви знаєте (для Alex): " + suggestions);
        List<Set<String>> allGroups = new ArrayList<>();
        allGroups.add(alexFriends);
        allGroups.add(mariaFriends);
        allGroups.add(bohdanFriends);
        allGroups.add(olenaFriends);
        System.out.println("Унікальних людей у мережі: " + uniqueNetworkSize(allGroups));
    }

    static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> result = SetMathUtils.difference(friendOfFriendSet, myFriends);
        result.remove(user);
        return result;
    }

    static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> everyone = new HashSet<>();
        for (int i = 0; i < allGroups.size(); i++) {
            everyone.addAll(allGroups.get(i));
        }
        return everyone.size();
    }

    static void task34() {
        System.out.println("Завдання 34");
        int[][] matrix = {
                {5, 0, 3, 8, 1},
                {2, 7, 0, 3, 9},
                {4, 4, 6, 0, 2},
                {1, 9, 3, 8, 0}
        };
        TreeSet<Integer> uniqueValues = new TreeSet<>();
        Set<Integer> firstRow = new HashSet<>();
        Set<Integer> lastRow = new HashSet<>();
        List<String> zeroCoords = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                uniqueValues.add(matrix[i][j]);
                if (i == 0) {
                    firstRow.add(matrix[i][j]);
                }
                if (i == matrix.length - 1) {
                    lastRow.add(matrix[i][j]);
                }
                if (matrix[i][j] == 0) {
                    zeroCoords.add(i + ";" + j);
                }
            }
        }
        System.out.println("Унікальні елементи матриці: " + uniqueValues);
        Set<Integer> common = new HashSet<>(firstRow);
        common.retainAll(lastRow);
        System.out.println("Є і в першому, і в останньому рядку: " + new TreeSet<>(common));
        System.out.println("Координати нулів (сирі): " + zeroCoords);
        ListIterator<String> lit = zeroCoords.listIterator();
        while (lit.hasNext()) {
            String[] parts = lit.next().split(";");
            lit.set("[row=" + parts[0] + ", col=" + parts[1] + "]");
        }
        System.out.println("Координати нулів (звіт): " + zeroCoords);
    }

    static void task35() {
        System.out.println("Завдання 35");
        Set<String> blacklistedDomains = new HashSet<>(Arrays.asList("spam-mail.biz", "free-money.xyz"));
        List<EmailMessage> inbox = new ArrayList<>();
        inbox.add(new EmailMessage("E-1", "university.ua", "Розклад занять", 0.05));
        inbox.add(new EmailMessage("E-2", "free-money.xyz", "Ви виграли мільйон", 0.99));
        inbox.add(new EmailMessage("E-3", "github.com", "Новий коміт", 0.10));
        inbox.add(new EmailMessage("E-4", "shop.ua", "Знижки -90%", 0.85));
        inbox.add(new EmailMessage("E-1", "university.ua", "Розклад занять", 0.05));
        inbox.add(new EmailMessage("E-5", "spam-mail.biz", "Терміново відкрийте", 0.40));
        inbox.add(new EmailMessage("E-6", "bank.ua", "Виписка за місяць", 0.20));
        inbox.add(new EmailMessage("E-3", "github.com", "Новий коміт", 0.10));
        inbox.add(new EmailMessage("E-7", "unknown.net", "Підозріла пропозиція", 0.80));
        int totalBefore = inbox.size();
        int blacklistedCount = 0;
        int highSpamCount = 0;
        int duplicatesCount = 0;
        Set<String> seenIds = new HashSet<>();
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage message = it.next();
            if (blacklistedDomains.contains(message.getSenderDomain())) {
                blacklistedCount++;
                it.remove();
            } else if (message.getSpamScore() >= 0.8) {
                highSpamCount++;
                it.remove();
            } else if (!seenIds.add(message.getId())) {
                duplicatesCount++;
                it.remove();
            }
        }
        System.out.println("+------------------------------+-------+");
        System.out.printf("| %-28s | %5d |%n", "Листів на вході", totalBefore);
        System.out.printf("| %-28s | %5d |%n", "Чорний список доменів", blacklistedCount);
        System.out.printf("| %-28s | %5d |%n", "spamScore >= 0.8", highSpamCount);
        System.out.printf("| %-28s | %5d |%n", "Дублікати за id", duplicatesCount);
        System.out.printf("| %-28s | %5d |%n", "Доставлено", inbox.size());
        System.out.println("+------------------------------+-------+");
        for (int i = 0; i < inbox.size(); i++) {
            System.out.println(inbox.get(i));
        }
    }

    static void task36() {
        System.out.println("Завдання 36");
        TreeSet<Interval> intervals = new TreeSet<>();
        intervals.add(new Interval(1, 4));
        intervals.add(new Interval(2, 6));
        intervals.add(new Interval(8, 10));
        intervals.add(new Interval(9, 12));
        intervals.add(new Interval(1, 4));
        intervals.add(new Interval(5, 6));
        intervals.add(new Interval(10, 11));
        System.out.println("Відрізків додано: 7, у TreeSet: " + intervals.size());
        System.out.println("Відсортовані відрізки: " + intervals);
        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> it = intervals.iterator();
        Interval first = it.next();
        double currentStart = first.getStart();
        double currentEnd = first.getEnd();
        while (it.hasNext()) {
            Interval next = it.next();
            if (next.getStart() <= currentEnd) {
                currentEnd = Math.max(currentEnd, next.getEnd());
            } else {
                merged.add(new Interval(currentStart, currentEnd));
                currentStart = next.getStart();
                currentEnd = next.getEnd();
            }
        }
        merged.add(new Interval(currentStart, currentEnd));
        double totalLength = 0;
        for (int i = 0; i < merged.size(); i++) {
            totalLength += merged.get(i).getLength();
        }
        System.out.println("Після злиття: " + merged);
        System.out.printf(Locale.US, "Сумарна довжина: %.2f%n", totalLength);
        Interval swapped = new Interval(7, 3);
        System.out.println("Відрізок (7; 3) після нормалізації: " + swapped);
    }

    static void task37() {
        System.out.println("Завдання 37");
        Set<AbstractFlight> schedule = new LinkedHashSet<>();
        schedule.add(new DomesticFlight("PS-101", 20, "Київ - Львів"));
        schedule.add(new InternationalCharterFlight("LO-202", 45, "Польща"));
        schedule.add(new InternationalCharterFlight("LH-303", 200, "Німеччина"));
        schedule.add(new DomesticFlight("PS-102", 240, "Київ - Одеса"));
        schedule.add(new InternationalCharterFlight("TK-404", 10, "Туреччина"));
        schedule.add(new InternationalCharterFlight("LO-205", 120, "Польща"));
        boolean duplicateAdded = schedule.add(new DomesticFlight("PS-101", 5, "Київ - Харків"));
        System.out.println("Дублікат рейсу PS-101: " + duplicateAdded);
        System.out.println("Рейсів у розкладі: " + schedule.size());
        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            AbstractFlight flight = it.next();
            if (flight.getDelayMinutes() > 180) {
                System.out.println("Скасовано (затримка > 180 хв): " + flight);
                it.remove();
            }
        }
        Set<String> countries = new TreeSet<>();
        it = schedule.iterator();
        while (it.hasNext()) {
            AbstractFlight flight = it.next();
            System.out.println("Активний: " + flight);
            if (flight instanceof InternationalFlight international) {
                countries.add(international.getDestinationCountry());
            }
        }
        System.out.println("Унікальні країни призначення: " + countries);
    }

    static void task38() {
        System.out.println("Завдання 38");
        Set<String> binancePairs = new TreeSet<>(Arrays.asList("BTC/USDT", "ETH/USDT", "BNB/USDT", "SOL/USDT", "XRP/USDT"));
        Set<String> krakenPairs = new TreeSet<>(Arrays.asList("BTC/USDT", "ETH/USDT", "SOL/USDT", "ADA/USDT", "DOT/USDT"));
        Set<String> arbitragePairs = SetMathUtils.intersection(binancePairs, krakenPairs);
        System.out.println("Пари для арбітражу (A ∩ B): " + new TreeSet<>(arbitragePairs));
        System.out.println("Тільки Binance (A \\ B): " + new TreeSet<>(SetMathUtils.difference(binancePairs, krakenPairs)));
        System.out.println("Тільки Kraken (B \\ A): " + new TreeSet<>(SetMathUtils.difference(krakenPairs, binancePairs)));
        System.out.println("Ексклюзивні пари (A △ B): " + new TreeSet<>(SetMathUtils.symmetricDifference(binancePairs, krakenPairs)));
        List<TradeOrder> orders = new ArrayList<>();
        orders.add(new TradeOrder("O-1", "BTC/USDT", 64000.0, 0.5));
        orders.add(new TradeOrder("O-2", "BNB/USDT", 580.0, 10.0));
        orders.add(new TradeOrder("O-3", "ETH/USDT", 3400.0, 2.0));
        orders.add(new TradeOrder("O-4", "SOL/USDT", 150.0, 0.0));
        orders.add(new TradeOrder("O-5", "ADA/USDT", 0.45, 1000.0));
        orders.add(new TradeOrder("O-6", "ETH/USDT", 3410.5, -1.0));
        orders.add(new TradeOrder("O-7", "SOL/USDT", 152.0, 30.0));
        orders.add(new TradeOrder("O-8", "BTC/USDT", 64100.0, 0.1));
        Iterator<TradeOrder> it = orders.iterator();
        while (it.hasNext()) {
            TradeOrder order = it.next();
            if (!arbitragePairs.contains(order.getPair()) || order.getVolume() <= 0) {
                System.out.println("Видалено ордер: " + order);
                it.remove();
            }
        }
        double liquidity = 0;
        for (int i = 0; i < orders.size(); i++) {
            TradeOrder order = orders.get(i);
            System.out.println("Лишився ордер: " + order);
            liquidity += order.getPrice() * order.getVolume();
        }
        System.out.printf(Locale.US, "Сумарна ліквідність: %.2f USDT%n", liquidity);
    }

    static void task39() {
        System.out.println("Завдання 39");
        List<RpgHero> party = new ArrayList<>();
        party.add(new WarriorHero("Артас", 40));
        party.add(new MageHero("Джайна", 25));
        party.add(new RangerHero("Сільвана", 30));
        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("--- Хід " + turn + " ---");
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero hero = it.next();
                boolean hasteApplied = hero.addBuff("HASTE");
                System.out.println(hero.getName() + ": HASTE " + (hasteApplied ? "накладено" : "вже діє, повторно не накладається"));
                if (hero instanceof Poisonable poisonable && poisonable.isPoisoned()) {
                    poisonable.tickPoison();
                    System.out.println(hero.getName() + " отруєний, hp = " + hero.getHp());
                }
                if (hero.getHp() > 0 && hero instanceof Regenerating regenerating) {
                    regenerating.healTurn();
                    System.out.println(hero.getName() + " відновлює здоров'я, hp = " + hero.getHp());
                }
                if (hero.getHp() <= 0) {
                    System.out.println(hero.getName() + " вибуває з бою!");
                    it.remove();
                }
            }
            System.out.println("Загін: " + party);
        }
    }

    static void task40() {
        System.out.println("Завдання 40");
        runFinalSummary();
        System.out.println("Усі класи практичної №11 компілюються та виводять результат.");
        System.out.println("Далі виконайте у терміналі в корені проєкту:");
        System.out.println("mvn clean test-compile");
        System.out.println("git status");
        System.out.println("git add src/main/java/semester1/practice11/");
        System.out.println("git commit -m \"feat(practice11): complete 40 tasks on Set, Iterator and OOP review\"");
        System.out.println("git push origin main");
    }

    static void runFinalSummary() {
        System.out.println("==============================================");
        System.out.println("   Підсумок: Set + Iterator + ООП");
        System.out.println("==============================================");

        System.out.println("[1] Дедуплікація List -> Set");
        List<Book> rawBooks = new ArrayList<>();
        rawBooks.add(new Book("111", "Java Core", 1999));
        rawBooks.add(new Book("222", "Algorithms", 2010));
        rawBooks.add(new Book("111", "Java Core", 1999));
        rawBooks.add(new Book("333", "Patterns", 2021));
        rawBooks.add(new Book("222", "Algorithms", 2010));
        Set<Book> uniqueBooks = new LinkedHashSet<>(rawBooks);
        System.out.println("У списку: " + rawBooks.size() + ", у множині: " + uniqueBooks.size());

        System.out.println("[2] Операції над множинами ISBN");
        Set<String> libraryA = new TreeSet<>();
        Iterator<Book> bookIt = uniqueBooks.iterator();
        while (bookIt.hasNext()) {
            libraryA.add(bookIt.next().getIsbn());
        }
        Set<String> libraryB = new TreeSet<>(Arrays.asList("222", "333", "444", "555"));
        System.out.println("Бібліотека A: " + libraryA);
        System.out.println("Бібліотека B: " + libraryB);
        System.out.println("Об'єднання: " + new TreeSet<>(SetMathUtils.union(libraryA, libraryB)));
        System.out.println("Перетин: " + new TreeSet<>(SetMathUtils.intersection(libraryA, libraryB)));
        System.out.println("Різниця A \\ B: " + new TreeSet<>(SetMathUtils.difference(libraryA, libraryB)));

        System.out.println("[3] Iterator.remove() та власний Iterable");
        Iterator<Book> it = uniqueBooks.iterator();
        while (it.hasNext()) {
            Book book = it.next();
            if (book.getYear() < 2000) {
                System.out.println("Видалено стару книгу: " + book.getTitle());
                it.remove();
            }
        }
        System.out.println("Залишилось книг: " + uniqueBooks.size());
        System.out.print("Прості числа до 30 (PrimeNumberGenerator):");
        for (int p : new PrimeNumberGenerator(30)) {
            System.out.print(" " + p);
        }
        System.out.println();

        System.out.println("[4] Поліморфна обробка фігур");
        List<AbstractShape> shapes = new ArrayList<>();
        shapes.add(new Circle("Коло", 2.0));
        shapes.add(new Rectangle("Прямокутник", 3.0, 4.0));
        shapes.add(new FixedStampSquare("Штамп (final-клас)", 5.0));
        for (int i = 0; i < shapes.size(); i++) {
            AbstractShape shape = shapes.get(i);
            if (shape instanceof Scalable sc) {
                sc.scale(2.0);
                System.out.println("Масштабовано: " + shape);
            } else {
                System.out.println("Без змін: " + shape);
            }
        }
        FinancialAsset bond = new GovernmentBond("UA-FINAL", 1000, 10.0);
        System.out.printf(Locale.US, "final-метод calculateAnnualProfit(): %.2f%n", bond.calculateAnnualProfit());
        System.out.println("==============================================");
    }
}

abstract class AbstractFlight {
    private final String flightCode;
    private final int delayMinutes;

    public AbstractFlight(String flightCode, int delayMinutes) {
        this.flightCode = flightCode;
        this.delayMinutes = Math.max(0, delayMinutes);
    }

    public String getFlightCode() {
        return flightCode;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    public abstract String getFlightType();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbstractFlight other)) {
            return false;
        }
        return this.flightCode.equals(other.flightCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightCode);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, %s, затримка=%d хв}",
                getClass().getSimpleName(), flightCode, getFlightType(), delayMinutes);
    }
}

abstract class AbstractSensor {
    private final String sensorId;
    private boolean active;

    public AbstractSensor(String sensorId, boolean active) {
        this.sensorId = sensorId;
        this.active = active;
    }

    public String getSensorId() {
        return sensorId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbstractSensor other)) {
            return false;
        }
        return this.sensorId.equals(other.sensorId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sensorId);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + sensorId + ", активний=" + active + "}";
    }
}

abstract class AbstractShape {
    private final String name;

    public AbstractShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, площа=%.2f}", getClass().getSimpleName(), name, area());
    }
}

class ArithmeticProgression implements Iterable<Double> {
    private final double first;
    private final double step;
    private final int count;

    public ArithmeticProgression(double first, double step, int count) {
        this.first = first;
        this.step = step;
        this.count = Math.max(0, count);
    }

    public double getFirst() {
        return first;
    }

    public double getStep() {
        return step;
    }

    public int getCount() {
        return count;
    }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                double value = first + index * step;
                index++;
                return value;
            }
        };
    }
}

final class Book {
    private final String isbn;
    private final String title;
    private final int year;

    public Book(String isbn, String title, int year) {
        this.isbn = isbn;
        this.title = title;
        this.year = year;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Book other)) {
            return false;
        }
        return this.isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{" + isbn + ", '" + title + "', " + year + "}";
    }
}

class BookYearDescComparator implements Comparator<Book> {
    @Override
    public int compare(Book a, Book b) {
        int byYear = Integer.compare(b.getYear(), a.getYear());
        if (byYear != 0) {
            return byYear;
        }
        int byTitle = a.getTitle().compareTo(b.getTitle());
        if (byTitle != 0) {
            return byTitle;
        }
        return a.getIsbn().compareTo(b.getIsbn());
    }
}

class BrokenPoint2D {
    private final int x;
    private final int y;

    public BrokenPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

interface Calibratable {
    void calibrate();
}

class Circle extends AbstractShape implements Scalable {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            radius *= factor;
        }
    }
}

class DomesticFlight extends AbstractFlight {
    private final String route;

    public DomesticFlight(String flightCode, int delayMinutes, String route) {
        super(flightCode, delayMinutes);
        this.route = route;
    }

    @Override
    public String getFlightType() {
        return "внутрішній, " + route;
    }
}

interface ElementFilter<T> {
    boolean accept(T element);
}

final class EmailMessage {
    private final String id;
    private final String senderDomain;
    private final String subject;
    private final double spamScore;

    public EmailMessage(String id, String senderDomain, String subject, double spamScore) {
        this.id = id;
        this.senderDomain = senderDomain;
        this.subject = subject;
        this.spamScore = Math.max(0.0, Math.min(1.0, spamScore));
    }

    public String getId() {
        return id;
    }

    public String getSenderDomain() {
        return senderDomain;
    }

    public double getSpamScore() {
        return spamScore;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "EmailMessage{%s, %s, '%s', spam=%.2f}", id, senderDomain, subject, spamScore);
    }
}

class FilteredIterator<T> implements Iterator<T> {
    private final Iterator<T> source;
    private final ElementFilter<T> filter;
    private T nextElement;
    private boolean hasNextElement;

    public FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
        this.source = source;
        this.filter = filter;
        advance();
    }

    private void advance() {
        hasNextElement = false;
        while (source.hasNext()) {
            T candidate = source.next();
            if (filter.accept(candidate)) {
                nextElement = candidate;
                hasNextElement = true;
                return;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return hasNextElement;
    }

    @Override
    public T next() {
        if (!hasNextElement) {
            throw new NoSuchElementException();
        }
        T result = nextElement;
        advance();
        return result;
    }
}

abstract class FinancialAsset {
    private final String ticker;
    protected double investedAmount;

    public FinancialAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = Math.max(0.0, investedAmount);
    }

    public String getTicker() {
        return ticker;
    }

    public abstract double annualYieldPercent();

    public final double calculateAnnualProfit() {
        return investedAmount * annualYieldPercent() / 100;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FinancialAsset other)) {
            return false;
        }
        return this.ticker.equals(other.ticker);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, вкладено=%.2f, дохідність=%.1f%%, прибуток=%.2f}",
                getClass().getSimpleName(), ticker, investedAmount, annualYieldPercent(), calculateAnnualProfit());
    }
}

final class FixedStampSquare extends AbstractShape {
    private final double side;

    public FixedStampSquare(String name, double side) {
        super(name);
        this.side = Math.max(0.0, side);
    }

    @Override
    public double area() {
        return side * side;
    }
}

class GovernmentBond extends FinancialAsset {
    private final double couponPercent;

    public GovernmentBond(String ticker, double investedAmount, double couponPercent) {
        super(ticker, investedAmount);
        this.couponPercent = couponPercent;
    }

    @Override
    public double annualYieldPercent() {
        return couponPercent;
    }
}

class HighGpaFilter implements ElementFilter<StudentRecord> {
    private final double minGpa;

    public HighGpaFilter(double minGpa) {
        this.minGpa = minGpa;
    }

    @Override
    public boolean accept(StudentRecord element) {
        return element.getGpa() >= minGpa;
    }
}

class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
    private final String destinationCountry;

    public InternationalCharterFlight(String flightCode, int delayMinutes, String destinationCountry) {
        super(flightCode, delayMinutes);
        this.destinationCountry = destinationCountry;
    }

    @Override
    public String getDestinationCountry() {
        return destinationCountry;
    }

    @Override
    public String getFlightType() {
        return "чартер, " + destinationCountry;
    }
}

interface InternationalFlight {
    String getDestinationCountry();
}

final class Interval implements Comparable<Interval> {
    private final double start;
    private final double end;

    public Interval(double start, double end) {
        if (start > end) {
            this.start = end;
            this.end = start;
        } else {
            this.start = start;
            this.end = end;
        }
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    public double getLength() {
        return end - start;
    }

    @Override
    public int compareTo(Interval other) {
        int byStart = Double.compare(this.start, other.start);
        if (byStart != 0) {
            return byStart;
        }
        return Double.compare(this.end, other.end);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Interval other)) {
            return false;
        }
        return this.start == other.start && this.end == other.end;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return "[" + start + "; " + end + "]";
    }
}

final class IntVector2D {
    private final int dx;
    private final int dy;

    public IntVector2D(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int dotProduct(IntVector2D other) {
        return this.dx * other.dx + this.dy * other.dy;
    }

    public double norm() {
        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean isZero() {
        return dx == 0 && dy == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IntVector2D other)) {
            return false;
        }
        return this.dx == other.dx && this.dy == other.dy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + dx + "; " + dy + ")";
    }
}

class MageHero extends RpgHero implements Poisonable {
    private int poisonTurnsLeft = 5;
    private static final int POISON_DAMAGE = 10;

    public MageHero(String name, int hp) {
        super(name, hp);
    }

    @Override
    public boolean isPoisoned() {
        return poisonTurnsLeft > 0;
    }

    @Override
    public void tickPoison() {
        hp -= POISON_DAMAGE;
        poisonTurnsLeft--;
    }

    @Override
    public String getHeroClass() {
        return "Маг";
    }
}

class MotionSensor extends AbstractSensor {
    public MotionSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }
}

class MultipleOfFilter implements ElementFilter<Integer> {
    private final int divisor;

    public MultipleOfFilter(int divisor) {
        this.divisor = divisor;
    }

    @Override
    public boolean accept(Integer element) {
        return element % divisor == 0;
    }
}

class MutableTag {
    private String label;

    public MutableTag(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MutableTag other)) {
            return false;
        }
        return Objects.equals(label, other.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label);
    }

    @Override
    public String toString() {
        return "MutableTag{" + label + "}";
    }
}

class Playlist implements Iterable<Song> {
    private final String title;
    private final Set<Song> tracks = new LinkedHashSet<>();

    public Playlist(String title) {
        this.title = title;
    }

    public boolean addSong(Song song) {
        if (song == null) {
            return false;
        }
        return tracks.add(song);
    }

    public int size() {
        return tracks.size();
    }

    public Set<Song> getTracksCopy() {
        return new LinkedHashSet<>(tracks);
    }

    @Override
    public Iterator<Song> iterator() {
        return Collections.unmodifiableSet(tracks).iterator();
    }

    @Override
    public String toString() {
        return "Playlist{'" + title + "', треків=" + tracks.size() + "}";
    }
}

interface Poisonable {
    boolean isPoisoned();

    void tickPoison();
}

class PrimeNumberGenerator implements Iterable<Integer> {
    private final int maxLimit;

    public PrimeNumberGenerator(int maxLimit) {
        this.maxLimit = maxLimit;
    }

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= Math.sqrt(n); d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int candidate = 2;

            @Override
            public boolean hasNext() {
                while (candidate <= maxLimit && !isPrime(candidate)) {
                    candidate++;
                }
                return candidate <= maxLimit;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int value = candidate;
                candidate++;
                return value;
            }
        };
    }
}

class RangerHero extends RpgHero implements Poisonable, Regenerating {
    private int poisonTurnsLeft = 2;
    private static final int POISON_DAMAGE = 6;
    private static final int HEAL_AMOUNT = 4;

    public RangerHero(String name, int hp) {
        super(name, hp);
    }

    @Override
    public boolean isPoisoned() {
        return poisonTurnsLeft > 0;
    }

    @Override
    public void tickPoison() {
        hp -= POISON_DAMAGE;
        poisonTurnsLeft--;
    }

    @Override
    public void healTurn() {
        hp += HEAL_AMOUNT;
    }

    @Override
    public String getHeroClass() {
        return "Лучник";
    }
}

class Rectangle extends AbstractShape implements Scalable {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        if (factor > 0) {
            width *= factor;
            height *= factor;
        }
    }
}

interface Regenerating {
    void healTurn();
}

abstract class RpgHero {
    private final String name;
    protected int hp;
    private final Set<String> activeBuffs = new HashSet<>();

    public RpgHero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean addBuff(String buff) {
        return activeBuffs.add(buff);
    }

    public abstract String getHeroClass();

    @Override
    public String toString() {
        return getHeroClass() + " " + name + " (HP " + hp + ", бафи " + new TreeSet<>(activeBuffs) + ")";
    }
}

interface Scalable {
    void scale(double factor);
}

class ServerLoadComparator implements Comparator<ServerNode> {
    @Override
    public int compare(ServerNode a, ServerNode b) {
        int byLoad = Double.compare(b.getCpuLoad(), a.getCpuLoad());
        if (byLoad != 0) {
            return byLoad;
        }
        return a.getHostName().compareTo(b.getHostName());
    }
}

class ServerNode implements Comparable<ServerNode> {
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;

    public ServerNode(String hostName, int pingMs, double cpuLoad) {
        this.hostName = hostName;
        this.pingMs = Math.max(0, pingMs);
        this.cpuLoad = Math.max(0.0, Math.min(1.0, cpuLoad));
    }

    public String getHostName() {
        return hostName;
    }

    public int getPingMs() {
        return pingMs;
    }

    public double getCpuLoad() {
        return cpuLoad;
    }

    @Override
    public int compareTo(ServerNode other) {
        int byPing = Integer.compare(this.pingMs, other.pingMs);
        if (byPing != 0) {
            return byPing;
        }
        return this.hostName.compareTo(other.hostName);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ServerNode{%s, пінг=%d мс, CPU=%.0f%%}", hostName, pingMs, cpuLoad * 100);
    }
}

final class SetMathUtils {
    private SetMathUtils() {
    }

    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
        Set<T> result = union(a, b);
        result.removeAll(intersection(a, b));
        return result;
    }
}

class SmartHomeHub implements Iterable<AbstractSensor> {
    private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

    public boolean addSensor(AbstractSensor sensor) {
        if (sensor == null) {
            return false;
        }
        return sensors.add(sensor);
    }

    public int size() {
        return sensors.size();
    }

    public int removeOfflineSensors() {
        int removedCount = 0;
        Iterator<AbstractSensor> it = sensors.iterator();
        while (it.hasNext()) {
            AbstractSensor sensor = it.next();
            if (!sensor.isActive()) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    public int calibrateAllSupported() {
        int calibratedCount = 0;
        for (AbstractSensor sensor : sensors) {
            if (sensor instanceof Calibratable c) {
                c.calibrate();
                calibratedCount++;
            }
        }
        return calibratedCount;
    }

    @Override
    public Iterator<AbstractSensor> iterator() {
        return Collections.unmodifiableSet(sensors).iterator();
    }
}

class SmokeSensor extends AbstractSensor implements Calibratable {
    public SmokeSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування датчика диму " + getSensorId());
    }
}

final class Song {
    private final String title;
    private final String artist;
    private final int durationSec;

    public Song(String title, String artist, int durationSec) {
        this.title = title;
        this.artist = artist;
        this.durationSec = Math.max(0, durationSec);
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Song other)) {
            return false;
        }
        return this.title.equals(other.title) && artist.equals(other.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Song{%s - %s, %d с}", artist, title, durationSec);
    }
}

class StudentRecord {
    private final String studentId;
    private String fullName;
    private double gpa;

    public StudentRecord(String studentId, String fullName, double gpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gpa = Math.max(0.0, Math.min(100.0, gpa));
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StudentRecord other)) {
            return false;
        }
        return this.studentId.equals(other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "StudentRecord{%s, %s, gpa=%.1f}", studentId, fullName, gpa);
    }
}

class TechStock extends FinancialAsset {
    private final double expectedYieldPercent;

    public TechStock(String ticker, double investedAmount, double expectedYieldPercent) {
        super(ticker, investedAmount);
        this.expectedYieldPercent = expectedYieldPercent;
    }

    @Override
    public double annualYieldPercent() {
        return expectedYieldPercent;
    }
}

class TempSensor extends AbstractSensor implements Calibratable {
    public TempSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public void calibrate() {
        System.out.println("Калібрування температурного датчика " + getSensorId());
    }
}

final class TradeOrder {
    private final String orderId;
    private final String pair;
    private final double price;
    private final double volume;

    public TradeOrder(String orderId, String pair, double price, double volume) {
        this.orderId = orderId;
        this.pair = pair;
        this.price = price;
        this.volume = volume;
    }

    public String getPair() {
        return pair;
    }

    public double getPrice() {
        return price;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TradeOrder other)) {
            return false;
        }
        return this.orderId.equals(other.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "TradeOrder{%s, %s, ціна=%.2f, об'єм=%.2f}", orderId, pair, price, volume);
    }
}

class UserSession {
    private final String token;
    private final int idleMinutes;

    public UserSession(String token, int idleMinutes) {
        this.token = token;
        this.idleMinutes = Math.max(0, idleMinutes);
    }

    public int getIdleMinutes() {
        return idleMinutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UserSession other)) {
            return false;
        }
        return this.token.equals(other.token);
    }

    @Override
    public int hashCode() {
        return Objects.hash(token);
    }

    @Override
    public String toString() {
        return "UserSession{" + token + ", простій=" + idleMinutes + " хв}";
    }
}

class ValidPoint2D {
    private final int x;
    private final int y;

    public ValidPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValidPoint2D other)) {
            return false;
        }
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class WarriorHero extends RpgHero implements Regenerating {
    private static final int HEAL_AMOUNT = 5;

    public WarriorHero(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void healTurn() {
        hp += HEAL_AMOUNT;
    }

    @Override
    public String getHeroClass() {
        return "Воїн";
    }
}
