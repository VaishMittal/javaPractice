class Student{
    void College(){
        System.out.println("college=ABESEC");
    }
}
class Branch extends Student{
    void BranchIs(){
        System.out.println("branch=computer engineering");
    }
}
class SingleInheritance{
    public static void main(String args[]){
        Branch b=new Branch();
        b.College();
        b.BranchIs();
    }
}