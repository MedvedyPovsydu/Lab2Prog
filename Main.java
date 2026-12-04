import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void optimization(int[] Arr){
        int j = 0;
        for(int i = 0; i < Arr.length; i++){
            if(Arr[i] == 0){
                if(j <= i) j = i +1;
                while (j < Arr.length && Arr[j] == 0) j++;
                if(j == Arr.length) break;
                Arr[i] = Arr[j];
                Arr[j] = 0;
            }
        }
    }

    public static boolean isNumber(String a){
        try {
            Integer.parseInt(a);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    //Метод для Bubble Sort
    public static void BubbleSort(int[] Arr) {
        int length = Arr.length;
        boolean flag;
        for (int i = 0; i < length - 1; i++) {
            flag = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (Arr[j] > Arr[j + 1]) {
                    int temp = Arr[j];
                    Arr[j] = Arr[j + 1];
                    Arr[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag) {
                break;
            }
        }
    }

    //Метод для Insertion Sort
    public static void InsertionSort(int[] Arr) {
        int length = Arr.length;
        for (int i = 1; i < length; ++i) {
            int item = Arr[i];
            int j = i - 1;
            while (j >= 0 && Arr[j] > item) {
                Arr[j + 1] = Arr[j];
                j = j - 1;
            }
            Arr[j + 1] = item;
        }
    }

    //Метод для Selection Sort
    public static void SelectionSort(int[] Arr) {
        int length = Arr.length;
        for (int i = 0; i < length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < length; j++) {
                if (Arr[j] < Arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = Arr[i];
                Arr[i] = Arr[minIndex];
                Arr[minIndex] = temp;
            }
        }
    }

    //Метод для Gnome Sort
    public static void GnomeSort(int[] Arr) {
        int length = Arr.length;
        int i = 0;
        while (i < length) {
            if (i == 0 || Arr[i] >= Arr[i - 1]) {
                i++;
            } else {
                int temp = Arr[i];
                Arr[i] = Arr[i - 1];
                Arr[i - 1] = temp;
                i--;
            }
        }
    }

    public static boolean LinearSearch(int[] arr, int target){
        for (int j : arr) {
            if (j == target) {
                return true;
            }
        }
        return false;

    }

    public static boolean binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return true;
            }
            else if (arr[mid] > target) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }
        return false;
    }

    public static int BinInter(int[] Arr, int a, int b) {
        int len = Arr.length;

        // если a > b, каждый элемент либо < a, либо > b, то есть подходят все
        if (a > b) return len;

        // lower_bound: индекс первого элемента >= a (столько элементов < a)
        int l = 0, r = len;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (Arr[m] < a) l = m + 1;
            else r = m;
        }
        int less = l;

        // upper_bound: индекс первого элемента > b (после него все элементы > b)
        l = 0;
        r = len;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (Arr[m] <= b) l = m + 1;
            else r = m;
        }
        int greater = len - l;

        // при a <= b множества не пересекаются, поэтому просто складываем
        return less + greater;
    }

    public static int LinInter(int[] Arr, int a, int b){
        int ret = 0;
        for (int j : Arr) {
            if (j < a || j > b) {
                ret++;
            }
        }
        return ret;
    }

    //Методы для Quick Sort //Метод нахождения опорного элемента
    private static int partition(int[] Arr, int low, int high) {
        int point = Arr[high];
        int i = low - 1;
        for (int j = low; j <= high - 1; j++){
            if (Arr[j] < point){
                i++;
                int temp = Arr[i];
                Arr[i] = Arr[j];
                Arr[j] = temp;
            }
        }
        int temp = Arr[i +1];
        Arr[i + 1] = Arr[high];
        Arr[high] = temp;

        return i+1;
    }
                                                    //Основной метод
    public static void QuickSort(int[] Arr, int low, int high){
        if (low<high){
            int pInd = partition(Arr, low, high);
            QuickSort(Arr, low, pInd - 1);
            QuickSort(Arr, pInd + 1, high);
        }
    }

    public static ArrayList<Integer> IndSearchUns(int[] Arr, int val){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < Arr.length; i++){
            if (Arr[i] == val){
                res.add(i);
            }
        }
        return res;
    }

    public static ArrayList<Integer> IndSearchS(int[] Arr, int val){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < Arr.length; i++){
            if (Arr[i] == val){
                res.add(i);
            }
            if (Arr[i] > val){
                break;
            }
        }
        return res;
    }

    public static int[] MaxMinS(int[] Arr){
        return new int[]{Arr[0], Arr[Arr.length-1]};
    }

    public static int[] MaxMinUns(int[] Arr){
        int max = Arr[0];
        int min = Arr[0];
        int len = Arr.length;
        for(int i = 0; i < len; i++){
            if(Arr[i] > max){
                max = Arr[i];
            }
            if(Arr[i] < min){
                min = Arr[i];
            }
        }
        return new int[]{min, max};
    }

    public static void swap(int[] Arr, int a, int b){
        int temp = Arr[a];
        Arr[a] = Arr[b];
        Arr[b] = temp;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] Array = new int[100];
        long t1;
        long t2;
        int[] ArrInProcess;
        System.out.println("Заполнение - 1");
        System.out.println("Сортировка - 2");
        System.out.println("Нахождение минимального и максимального элементов - 3");
        System.out.println("Среднее значение - 4");
        System.out.println("Подсчёт элементов меньше a или больше b (a и b вводится вручную) - 5");
        System.out.println("Бинарный поиск - 6");
        System.out.println("Обмен элементов - 7");
        System.out.println("Оптимизация массива - 8");
        System.out.println("Для выхода введите 'exit'");
        while (true){
            System.out.println("\nВведите число для указания режима работы");
            String mode = scanner.next();
            scanner.nextLine();
            switch(mode) {
                case "1":                                                                                   //генерация массива
                    System.out.println("Пожалуйста, укажите режим ввода (Случайный - 1/Ручной - 2)");
                    String arrmode = scanner.nextLine();
                    if (arrmode.equals("1")) {
                        java.util.Random rnd = new java.util.Random();
                        for (int i = 0; i < 100; i++) {
                            Array[i] = rnd.nextInt(199) - 99;
                        }
                    } else if (arrmode.equals("2")) {
                        System.out.println("Предупреждение - допустим только числовой ввод");
                        for (int i = 0; i < 100; i++) {
                            String input = scanner.nextLine();
                            if(!(isNumber(input))){
                                System.out.println("Недопустимый ввод");
                                break;
                            }
                            Array[i] = Integer.parseInt(input);
                        }
                    } else {
                        System.out.println("Неизвестный");
                    }
                    System.out.println("Итоговый массив - " + Arrays.toString(Array));
                    break;
                case "2":                                                                                    //Сортировки
                    long mid1 = 0;
                    long mid2 = 0;
                    long mid3 = 0;
                    long mid4 = 0;
                    long mid5 = 0;
                    for(int i = 0; i < 10000; i++) {
                        ArrInProcess = Arrays.copyOf(Array, Array.length);
                        t1 = System.nanoTime();
                        BubbleSort(ArrInProcess);
                        t2 = System.nanoTime();
                        mid1 += (t2-t1);

                        ArrInProcess = Arrays.copyOf(Array, Array.length);
                        t1 = System.nanoTime();
                        InsertionSort(ArrInProcess);
                        t2 = System.nanoTime();
                        mid2 += (t2-t1);

                        ArrInProcess = Arrays.copyOf(Array, Array.length);
                        t1 = System.nanoTime();
                        SelectionSort(ArrInProcess);
                        t2 = System.nanoTime();
                        mid3 += (t2-t1);

                        ArrInProcess = Arrays.copyOf(Array, Array.length);
                        t1 = System.nanoTime();
                        GnomeSort(ArrInProcess);
                        t2 = System.nanoTime();
                        mid4 += (t2-t1);

                        ArrInProcess = Arrays.copyOf(Array, Array.length);
                        t1 = System.nanoTime();
                        QuickSort(ArrInProcess, 0, ArrInProcess.length - 1);
                        t2 = System.nanoTime();
                        mid5 += (t2-t1);

                    }
                    System.out.println("Сортировка через BubbleSort в среднем заняла " + mid1/10000 + " наносекунд");
                    System.out.println("Сортировка через InsertionSort в среднем заняла " + mid2/10000 + " наносекунд");
                    System.out.println("Сортировка через SelectionSort в среднем заняла " + mid3/10000 + " наносекунд");
                    System.out.println("Сортировка через GnomeSort в среднем заняла " + mid4/10000 + " наносекунд");
                    System.out.println("Сортировка через QuickSort в среднем заняла " + mid5/10000 + " наносекунд");
                    break;
                case "3":                                                                                                            //Макс и мин
                    long midMINMAX = 0;
                    ArrInProcess = Arrays.copyOf(Array, Array.length);

                    for(int i = 0; i < 100000; i++) {
                        t1 = System.nanoTime();
                        int[] mn = MaxMinUns(ArrInProcess);
                        t2 = System.nanoTime();
                        midMINMAX += (t2 - t1);
                    }
                    System.out.println("Линейный поиск минимального и максимального элемнтов ("+ Arrays.toString(MaxMinUns(ArrInProcess)) +") в неотсортированном массиве в среднем занял " + (midMINMAX/100000) + " наносекунд");

                    QuickSort(ArrInProcess, 0, ArrInProcess.length-1);
                    
                    long midMINMAXUNS = 0;
                    for(int i = 0; i < 100000; i++) {
                        t1 = System.nanoTime();
                        int[] mn = MaxMinS(ArrInProcess);
                        t2 = System.nanoTime();
                        midMINMAXUNS += (t2 - t1);
                    }
                    System.out.println("Линейный поиск минимального и максимального элемнтов ("+ Arrays.toString(MaxMinS(ArrInProcess)) +") в отсортированном массиве в среднем занял " + (midMINMAXUNS/100000) + " наносекунд");
                    break;
                case "4":                                                                                   //Среднее значение
                    ArrInProcess = Arrays.copyOf(Array, Array.length);
                    int[] mn = MaxMinUns(ArrInProcess);
                    int avr = Math.round(((float) (mn[1] + mn[0]) )/2);

                    long midMINMAXAV = 0;
                    for(int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        ArrayList<Integer> temp = IndSearchUns(ArrInProcess, avr);
                        t2 = System.nanoTime();
                        midMINMAXAV += (t2 - t1);
                    }
                    System.out.println("Поиск индексов(" + IndSearchUns(ArrInProcess, avr) + "), " + IndSearchUns(ArrInProcess, avr).toArray().length + " штук в неотсортированном массиве в среднем занял " + (midMINMAXAV/1000000) + " наносекунд");

                    midMINMAXAV = 0;
                    QuickSort(ArrInProcess, 0, ArrInProcess.length-1);

                    for(int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        ArrayList<Integer> temp = IndSearchS(ArrInProcess, avr);
                        t2 = System.nanoTime();
                        midMINMAXAV += (t2 - t1);
                    }
                    System.out.println("Поиск индексов(" + IndSearchS(ArrInProcess, avr) + "), " + IndSearchS(ArrInProcess, avr).toArray().length + " штук в отсортированном массиве в среднем занял " + (midMINMAXAV/1000000) + " наносекунд");

                    break;
                case "5":                                                                                       //поиск интервала
                    ArrInProcess = Arrays.copyOf(Array, Array.length);
                    QuickSort(ArrInProcess, 0, ArrInProcess.length-1);
                    System.out.println("Введите числа a и b");

                    String as = scanner.nextLine();
                    String bs = scanner.nextLine();
                    if (!(isNumber(as) && isNumber(bs))){
                        System.out.println("Некорректный ввод(Символ не является числом или несколько чисел указаны в одной строке)");
                        break;
                    }
                    int a = Integer.parseInt(as);
                    int b = Integer.parseInt(bs);

                    long interv = 0;
                    for (int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        int temp = LinInter(ArrInProcess, a, b);
                        t2 = System.nanoTime();
                        interv += (t2 - t1);
                    }
                    System.out.println("Подсчет количества элементов(" + LinInter(ArrInProcess, a, b) + ") линейным поиском занял примерно " + (interv / 1000000) + " наносекунд");

                    interv = 0;
                    for (int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        int temp = BinInter(ArrInProcess, a, b);
                        t2 = System.nanoTime();
                        interv += (t2 - t1);
                    }
                    System.out.println("Подсчет количества элементов(" + BinInter(ArrInProcess, a, b) + ") бинарным поиском занял примерно " + (interv / 1000000) + " наносекунд");
                    break;
                case "6":                                                                                       //Проверка поиском
                    ArrInProcess = Arrays.copyOf(Array, Array.length);
                    QuickSort(ArrInProcess, 0, ArrInProcess.length-1);
                    System.out.println("Введите число");

                    String sns = scanner.nextLine();
                    if (!(isNumber(sns))){
                        System.out.println("Некорректный ввод(Символ не является числом или несколько чисел указаны в одной строке)");
                        break;
                    }
                    int sn = Integer.parseInt(sns);

                    long search = 0;
                    for(int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        boolean temp = LinearSearch(ArrInProcess, sn);
                        t2 = System.nanoTime();
                        search += (t2 - t1);
                    }
                    System.out.println("Проверка наличия элемента в отсортированном массиве("+ LinearSearch(ArrInProcess, sn) +") линейным поиском заняло примерно " + (search/1000000) + " наносекунд");

                    search = 0;
                    for(int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        boolean temp = binarySearch(ArrInProcess, sn);
                        t2 = System.nanoTime();
                        search += (t2 - t1);
                    }
                    System.out.println("Проверка наличия элемента в отсортированном массиве("+ binarySearch(ArrInProcess, sn) +") бинарным поиском заняло примерно " + (search/1000000) + " наносекунд");

                    break;
                case "7":                                                                                                       //Обмен элементов
                    ArrInProcess = Arrays.copyOf(Array, Array.length);
                    System.out.println("Введите индексы для обмена");
                    String ind1s = scanner.nextLine();
                    String ind2s = scanner.nextLine();
                    if (!(isNumber(ind1s) && isNumber(ind2s))){
                        System.out.println("Некорректный ввод(Символ не является числом или несколько чисел указаны в одной строке)");
                        break;
                    }
                    int ind1 = Integer.parseInt(ind1s);
                    int ind2 = Integer.parseInt(ind2s);
                    if(ind1>Array.length-1 || ind1<0 || ind2>Array.length-1 || ind2<0){
                        System.out.println("Индекс выходит за пределы массива");
                        break;
                    }
                    long swapt = 0;
                    for(int i = 0; i < 1000000; i++) {
                        t1 = System.nanoTime();
                        swap(ArrInProcess, ind1, ind2);
                        t2 = System.nanoTime();
                        swapt += (t2 - t1);
                    }
                    System.out.println("На перестановку элементов в среднем затрачивается " + (swapt/1000000) + " наносекунд");

                    break;
                case "8":                                                           //оптимизация
                    optimization(Array);
                    System.out.println("Массив оптимизирован");
                    System.out.println(Arrays.toString(Array));
                    break;
                default:
                    if(!mode.equals("exit")) {
                        System.out.println("Неизвестный режим");
                        break;
                    }
            }
            if (mode.equals("exit")){
                break;
            }
        }
    }
}