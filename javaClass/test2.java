class person{
   private String name;
   private int age;
   private String country;

   // person()
   // {
   //  name="Vaishnavi mittal";
   //  age=19;
   //  country="India";
   //  System.out.println(name+" "+age+ " "+country);
   // }

   public String getName(){
      return name;
   }
   public void setName(String n){
    this.name=n;
   }

   
   public int getAge(){
    return age;
 }
 public void setAge(int a){
    this.age=a;
   }
   


  public String getCountry(){
    return country;
 }
 public void setCountry(String c){
    this.country=c;
   }
    
}
class test2{
    public static void main(String args[]){
        person p=new person();
        p.setName("vaishnavi mittal");
        System.out.println("name :" + p.getName());
        p.setAge(19);
        System.out.println("age :" + p.getAge());
        p.setCountry("India");
        System.out.println("country :" + p.getCountry());
    }
}
