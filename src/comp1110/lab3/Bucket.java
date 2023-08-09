package comp1110.lab3;

public class Bucket {
    private final double capacity;
    private double contents;
    Bucket(double capacity){
        this.capacity=capacity;
        this.contents=0;
    }
    public double getCapacity(){
        return this.capacity;
    }

    public double getContents() {
        return contents;
    }
    public double empty(){
        double a = this.contents;
        this.contents=0;
        return a;
    }
    public void add(double amount){
        double a = this.contents+amount;
        if (a>this.capacity){
            this.contents=this.capacity;
        }else{
            this.contents=a;
        }
    }
    class StackableBucket extends Bucket{
        private StackableBucket innerBuck = null;
        private String name;
        StackableBucket(double capacity,String name) {
            super(capacity);
            this.name = name;
        }
        public StackableBucket getInnerBuck(){
            return this.innerBuck;
        }
        public void setInnerBucket(StackableBucket smallerBucket){
            if(smallerBucket.getCapacity()>this.getCapacity()){
                System.out.println("Too large to stack!");
            } else if (this.innerBuck != null) {
                this.innerBuck.setInnerBucket(smallerBucket);
            }else{
                this.innerBuck = smallerBucket;
            }
        }
    }
    public static void main(String[] args) {
        Bucket big = new Bucket(10.0);
        Bucket small = new Bucket(1.0);
        big.add(20.0);
        small.add(20.0);
        System.out.println(big.getContents());
        System.out.println(small.getContents());
        big.empty();
        big.add(small.empty());
    }
}

