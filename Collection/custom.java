package Collection;
class Data{
    private Integer num;
    private String name;

    Data(int _num, String _name){
        this.num=_num;
        this.name=_name;
    }

    public void setNum(Integer _num){
        this.num=_num;
    }
    public void setName(String _name){
        this.name=_name;
    }
    public Integer getNum(){
        return num;
    }
    public String getName(){
        return name;
    }
}
class Revenue{
    public Integer reven;
    Revenue(int _reven){
        this.reven=_reven;
    }

}
public class custom {
    public static void main(String[] args) {
        Data dataDB1=new Data(19,"Soham");
        Data dataDB2=new Data(15,"Rohit");
        dataDB2.setName("Vedashri");
        System.out.println(dataDB2.getName());

        Revenue rev=new Revenue(150);
        System.out.println(rev.reven);
    }
}
