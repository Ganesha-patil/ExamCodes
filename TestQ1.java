class TestQ1
{
   public static void main(String args[])
   {
   for(int i=0; i<5; i++) // i loop
     {
	for(int j=0; j<i+i+1; j++)   // j always more than duble of i + 1
	{  char ch='A';
  	   if(i>j){   // if 0 > 0
	       System.out.print(" "+(char)((int)ch+j));}  // 
	   else{
	       System.out.print(" "+(char)((int)ch+i+i-j));}  // 65 + 0 + 0
	}
        System.out.println();
    }  
  }
}