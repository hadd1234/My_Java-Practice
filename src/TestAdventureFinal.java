import java.util.Scanner;
import java.io.File;
import java.io.IOException;

class Room {
    int roomNumber;
    String roomName;
    String roomDescription;
    int numExit;
    String[] exits = new String[10];
    int[] destination = new int[10];
}

public class TestAdventureFinal {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Room[] rooms = loadRoomFromFile("C:\\Users\\Harshad\\eclipse-workspace\\Java Practice\\text-adventure-rooms.txt");
        
        // Example: Printing loaded rooms
        for (Room r : rooms) {
            if (r != null) {
                System.out.println("Room: " + r.roomNumber + " - " + r.roomName);
            }
        }
    }

    public static Room[] loadRoomFromFile(String fileName) {
        Scanner file = null;
        try {
            file = new Scanner(new File(fileName));
        } catch (IOException e) {
            System.err.println("Not able to open file for reading: " + fileName);
            System.exit(1);
        }

        int numRoom = file.nextInt();
        file.nextLine(); // Move to the next line after reading int

        Room[] rooms = new Room[numRoom];

        for (int i = 0; i < numRoom; i++) {
            Room room = new Room();
            room.roomNumber = file.nextInt();
            file.nextLine(); // Move to the next line
            room.roomName = file.nextLine();
            room.roomDescription = file.nextLine();
            room.numExit = file.nextInt();
            file.nextLine(); // Move to the next line

            for (int j = 0; j < room.numExit; j++) {
                room.exits[j] = file.next();
                room.destination[j] = file.nextInt();
            }
            file.nextLine(); // Move to the next line

            rooms[i] = room;
        }

        file.close();
        return rooms;
    }
}
