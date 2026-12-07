//Lily Fraser
//APCSA
//Bubble.java

public class Bubble
{
    int sort[] = {3, 7, 11, 19, 2, 8, 4, 16};
    int sizeArray = 8;
    int temp;
    public void Bubble()
    {
        for(int j = 0; j < sizeArray; j++)
        {
            for(int i = 1; i < sizeArray; i++)
            {
                if(sort[i-1] > sort[i])
                {
                    temp = sort[i-1];
                    sort[i-1] = sort[i];
                    sort[i] = temp;
                }
            }
        }
        for(int k = 0; k < sizeArray; k++)
        {
            System.out.println(sort[k]+ " ");
        }
    }
}