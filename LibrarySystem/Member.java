public class Member
{
	private String bookId;
	private String bookName;
	private String memberId;
	private String memberName;
	private String memberType;
	
	public Member(String bookId,String bookName,String memberId,String memberName,String memberType)
	{
		this.memberId=memberId;
		this.memberName=memberName;
		this.memberType=memberType;
		this.bookId=bookId;
		this.bookName=bookName;
	}
	
	public String getBookId()
	{
		return bookId;
	}
	public String getBookName()
	{
		return bookName;
	}
	public String getMemberId()
	{
		return memberId;
	}
	public String getMemberName()
	{
		return memberName;
	}
	public String getMemberType()
	{
		return memberType;
	}
}