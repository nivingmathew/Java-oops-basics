package cdac;

import java.util.Stack;

public class BrowserHistory 
{
    public static void main(String[] args) 
    {
        Stack<String> history = new Stack<>();

        history.push("google.com");
        history.push("cdac.com");
        history.push("youtube.com");

        history.pop();

        if (!history.isEmpty()) 
        {
            System.out.println(history.peek());
        }
        System.out.println();

        for (String url : history) 
        {
            System.out.println(url);
        }
    }
}
