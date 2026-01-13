public class StaticInstance4 {
    private static int totalBooks;
    public static String libraryName;
    private int id;
    private String author;
    private String title;

    static{
        totalBooks=0;
        libraryName = "Rk Library";
    }

    {
        id=++totalBooks;
    }
    
    StaticInstance4(){
        this.author=null;
        this.title=null;
    }
    StaticInstance4(String title , String author){
        this.author=author;
        this.title=title;
    }
    void display(){
        System.out.println("BookId:  "+id+"  author:"+author+"   title:"+title);
    }
    public static void main(String[] args) {
        StaticInstance4 b1=new StaticInstance4("TheroyofRelativity","AlberEinstien");
        StaticInstance4 b2=new StaticInstance4("The Monk Who sold his Ferari","Robert");
        StaticInstance4 b3=new StaticInstance4("Theroy of everything","Stephen Hawking"); 
        StaticInstance4 b4=new StaticInstance4();
        b1.display();
        b2.display();
        b3.display();
        b4.display(); }
}
//conclusion
/* to demonstrate importance of static block  */