class a {
    private String name,country;
    private int age;
    
    a()
    {
        name="Vaishnavi";
        age=19;
        country="India";
        System.out.println("Name: "+name +" Age: "+ age +" Country: " +country);
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
    this.country = country;
    }
    
    public int getAge() {
    return age;
    }
    
    public void setAge(int age) {
    this.age = age;
    }
    }
    
    class insaan{
    public static void main(String[] args) {
    a obj =new a();
}
}