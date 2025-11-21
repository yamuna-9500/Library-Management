public class Book
{
	private String bookId;
	private String bookName;
	private String author;
	
    public Book(String bookId,String bookName,String author)
	{
		this.bookId=bookId;
		this.bookName=bookName;
		this.author=author;
	}
	
	public String getBookId()
	{
		return bookId;
	}
	public String getBookName()
	{
		return bookName;
	}
	public String getAuthor()
	{
		return author;
	}
}