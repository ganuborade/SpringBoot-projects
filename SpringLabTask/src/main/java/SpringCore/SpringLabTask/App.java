package SpringCore.SpringLabTask;

/**
 * Hello world!
 *
 */
public class App 
{
	
	public static void getLogic(int a)
	{
		System.out.println("method started..");
		if(a==20)
		{
			System.out.println("Logic match");
		}
		
		System.out.println("Login end");
		
		System.out.println("method end");
	}
    public static void main( String[] args )
    {
        System.out.println( "main method staretde" );
        App.getLogic(10);
        System.out.println("maon method end");
        
        		
    }
}
