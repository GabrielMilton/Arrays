public class Arrays {

    public int[] Nums;
    public Astronout[] astros;

    public static void main(String[] args) {
        System.out.println("Welcome to awesome Arrays");

        new Arrays();
    }
    public Arrays (){
        Nums = new int[10];

        astros = new Astronout[7];
        Nums[9] = 11;
        Nums[8] = 21;
        Nums[7] = 56;
        Nums[6] = 69;
        Nums[5] = (int)(Math.random()*100);
        Nums[3] = 42;
        Nums[2] = 76;
        Nums[1] = 80;
        Nums[0] = 0;
        for(int c = 0; c<Nums.length; c = c +1){
            Nums[c] = (int)(Math.random()*100)+1;
        }

        //todo: use a for loop to fill the arry with random number [1,100]
        //todo: add nunbers to all buckets in labes 0-8
        //todo: make a method called sumArray that ads all the numbers in num together
        //hint: use a for loop
        //System.out.println(Nums[5]);
        Astronout A1 = new Astronout();
        displayArray();
        sumArray();
        averageNum();
        maxNum();
        minNum();
        A1.Printinfo();
        A1.eyes = 3;
        astros[4] = new Astronout();
        astros[4].eyes = 3;
        astros[4].name = "Gerald";
        astros[4].Printinfo();
        astros[1] = new Astronout();
        astros[1].eyes= 5;
        astros[1].name = "Jack";
        astros[1].Printinfo();
        astros[2] = new Astronout();
        astros[2].eyes= 5;
        astros[2].name = "Tyr";
        astros[2].Printinfo();
        astros[3] = new Astronout();
        astros[3].eyes= 531;
        astros[3].name = "Macbeth";
        astros[3].Printinfo();
        astros[1] = new Astronout();
        astros[1].eyes= 5;
        astros[1].name = "Jack";
        astros[1].Printinfo();
        astros[5] = new Astronout();
        astros[5].eyes= 305;
        astros[5].name = "NUNEZ";
        astros[5].Printinfo();
        astros[6] = new Astronout();
        astros[6].eyes= 23;
        astros[6].name = "SELAS";
        astros[6].Printinfo();


    }

    //make a method called displayArray that prints all of the numbers in the Array
    //only use one sout

    public void displayArray(){
        for(int x=0; x<Nums.length; x=x+1){
            System.out.println(Nums[x]);
        }
    }

    public void sumArray(){
        int total = 0;
            for (int z=0; z<Nums.length; z=z+1){
               total = total + Nums[z];
            }
        System.out.println(total);
        }

        public void averageNum(){
            System.out.println(java.util.Arrays.stream(Nums).average());

        }

    public void maxNum(){
        System.out.println(java.util.Arrays.stream(Nums).max());

    }
    public void minNum(){
        System.out.println(java.util.Arrays.stream(Nums).min());
    }



    }


