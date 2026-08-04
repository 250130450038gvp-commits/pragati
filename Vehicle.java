public class Vehicle{
    private String name;
    private String brand;
   private float price;
    private String color;

    public void setName(String n){
        this.name=n;
        
    }
    public void setBrand(String b){
         this.brand=b;
    }
     public void setColor(String c){
         this.color=c;
    }
     public void setPrice(float p){
         this.price=p;
    }
    
    
    public String getName(){
        return name;
       
    }
    public String getBrand(){
        return brand;
   }
    public String getColor(){
        return color;
    }
    public Float getPrice(){
        return price;
    }
}