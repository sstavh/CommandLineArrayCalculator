public  class Main  {
    public static void main(String[] args) {
        if(args.length== 0){
            System.out.println("Будь ласка, передайте числа як параметри з командного рядка.");
            return;
        }


        int[] numbers = new int[args.length];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        int proukt = 1;
        boolean hasOlds = false;
        for (int i = 1; i < numbers.length; i += 2) {
            proukt *= numbers[i];
            hasOlds = true;
        }

        System.out.println("Сума всіх елементів: " + sum);
        if (hasOlds) {
            System.out.println("Добуток елементів з непарним індексом: " + proukt);
        } else {
            System.out.println("Немає елементів з непарним індексом.");
        }
    }
}