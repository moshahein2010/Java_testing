public class empty {
    public int sumOfEvenDigits(int num){
    int sum = 0;
    while(num > 0){
        int digit = num % 10;
        if(digit % 2 == 0){
            sum += digit;
        }
        num /= 10;
    }

    return sum;
    }

    public int checkPasscodes(int start, int end){
        int validNumber = 0;
        for(int i = start; i <= end; i++)
        {
            int sum = sumOfEvenDigits(i);
            if(sum >= 10)
            {
                System.out.println(i + " - Valid");
                validNumber++;
            }
            else
            {
                System.out.println(i + " - Invalid");
            }
        }


        return validNumber;
    }




    public static void main(String[] args){
        empty obj = new empty();
        System.out.println(obj.checkPasscodes(9000, 9500));
    }
}
