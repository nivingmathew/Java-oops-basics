package cdac;

import java.util.LinkedList;

class Station 
{
    int stationId;
    String stationName;
    String arrivalTime;

    public Station(int stationId, String stationName, String arrivalTime) 
    {
        this.stationId = stationId;
        this.stationName = stationName;
        this.arrivalTime = arrivalTime;
    }

    void displayStation() 
    {
        System.out.println(stationId + " " + stationName + " " + arrivalTime);
    }
}

public class TrainStation
{
    public static void main(String[] args) 
    {
        LinkedList<Station> list = new LinkedList<>();

        list.add(new Station(1, "Pune Central", "10:00"));
        list.add(new Station(2, "Dadar", "12:30"));

        for (Station s : list) 
        {
            s.displayStation();
        }
        System.out.println();

        list.addFirst(new Station(0, "Bangalore", "05:00"));

        list.addLast(new Station(3, "Chennai", "18:00"));

        int removeId = 2;
        int pos = -1;
        for (int i = 0; i < list.size(); i++) 
        {
            if (list.get(i).stationId == removeId) 
            {
                pos = i;
            }
        }
        if (pos != -1) 
        {
            list.remove(pos);
        }

        for (Station s : list) 
        {
            s.displayStation();
        }
    }
}
