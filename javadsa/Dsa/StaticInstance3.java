public class StaticInstance3 {
    private static int nextid=1;
    private int id;
    private String author;
    private String title;
    {
        id = nextid++;//first assigns nextid to id and then increments nextid(post increment operator)
    }
    StaticInstance3(){
        this.author=null;
        this.title=null;
    }
    StaticInstance3(String  title,String author)
    {
        this.author=author;
        this.title=title;
    }
    public void displayBookInfo() {
        System.out.println("Book ID: " + id + ", Title: " + title + ", Author: " + author);
    }

    public static void main(String[] Rk) {
        StaticInstance3 b1=new StaticInstance3("TheroyofRelativity","AlberEinstien");
        StaticInstance3 b2=new StaticInstance3("The Monk Who sold his Ferari","Robert");
        StaticInstance3 b3=new StaticInstance3("Theroy of everything","Stephen Hawking"); 
        StaticInstance3 b4=new StaticInstance3();
        b1.displayBookInfo();
        b2.displayBookInfo();
        b3.displayBookInfo();
        b4.displayBookInfo();

    }
}
//conclusion
/* this code representig the importance of instance blocks 
 *that the block must execute before constructor , i.e, even though the whater ever the book it may have null author or having author must have id 
 *static varaible tracks constantly book id
 */