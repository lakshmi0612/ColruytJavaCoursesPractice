public record Product2(int id, String name, double price) {

    //Compact constructor
    public Product2{

        if(id<0){
            throw new IllegalArgumentException("Invalid id");
        }

        if (name.equals( " ")){
            throw new IllegalArgumentException("Name must not be null or blank");
        }

        if(price < 0) throw new IllegalArgumentException("Price must not be negative");
    }
}
