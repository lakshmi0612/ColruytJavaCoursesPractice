import BookManagement.Book;
import MemberManagement.Member;
import com.sun.source.tree.ReturnTree;

import java.util.ArrayList;
import java.util.Collection;

public class Librarian {

    public void addbook(Book book){

        if(bookExists(book)){
            System.out.println("Another book with the same id exists! Please recheck the id entered!!");
            return;
        }

        Library.bookMap.put(book.getID(), book);

    }

    private boolean bookExists(Book book) {
        if(Library.bookMap.containsKey(book.getID())) return true;
        return false;
    }

    public void viewAllBooks(){
        ArrayList<Book> books = (ArrayList<Book>) Library.bookMap.values();

        System.out.println("Available Books are :");

        for(int i = 0; i < Library.bookMap.size(); i++){
            System.out.println(i + ". "+books.get(i).getTitle()+" ID : "+books.get(i).getID());
        }
    }

    public boolean searchBookById(int id){
        return Library.bookMap.containsKey(id);
    }

    public boolean searchBookByName(String name){
        ArrayList<Book> books = (ArrayList<Book>) Library.bookMap.values();
        for (int i = 0; i < books.size(); i++){
            if(books.get(i).getTitle().equals(name)) return true;
        }
        return false;
    }

    public void removeBookUsingID(int id){
        Library.bookMap.remove(id);
    }

    public int availableCopies(int id){
        return Library.bookMap.get(id).getAvailableCopies();
    }

    public void addMember(Member member){
        if(memberExists(member)){
            System.out.println("Another member with the same id exists! Please recheck the id entered!!");
            return;
        }

        Library.memberMap.put(member.getId(), member);
    }

    private boolean memberExists(Member member) {
        if(Library.memberMap.containsKey(member.getId())) return true;
        return false;
    }

    public void viewAllMembers(){
        ArrayList<Member> members = (ArrayList<Member>) Library.memberMap.values();

        System.out.println("Available Books are :");

        for(int i = 0; i < Library.memberMap.size(); i++){
            System.out.println(i + ". "+members.get(i).getName()+" ID : "+members.get(i).getId());
        } //Continueeeee hereeeeee
    }



}
