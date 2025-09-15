class Tableparse {
    public static void main(String[]args)
    {
       if (args.length == 0)
       {
          System.out.println("give the no which you want to print table");
          return;
       }
       
       int n = Integer.parseInt(args[0]);
       System.out.println("the table of " + n + " are ...");
       for(int i=1;i<=10;i++){
        System.out.println(+ n + "*" + i +"=" +n*i);
       }
       System.out.println("Thank you ");
    }
}
