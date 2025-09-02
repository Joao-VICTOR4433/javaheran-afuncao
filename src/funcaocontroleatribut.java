public class funcaocontroleatribut {
    private String name;
    private String nacionalidade;
    public funcaocontroleatribut(String name,String nacionalidade){
        this.name=name;
        this.nacionalidade=nacionalidade;
    }
    public String getName(){
        return name;
    }
    public void  setName(String name){
        this.name=name;
    }
    public void  setNacionalidade(String nacionalidade){
        this.nacionalidade=nacionalidade;
    }
    public String toString(){
        return "O autor(a) é:"+name+",a nacionalidade dele é "+nacionalidade;

    }
    public static void main(String[]args){
        funcaocontroleatribut autor=new funcaocontroleatribut("João Victor Nogueira Alves","Brasileiro");
        System.out.println(autor);
    }

}
