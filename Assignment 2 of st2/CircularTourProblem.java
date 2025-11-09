class PetrolPump {
    int petrol, distance;
    PetrolPump(int petrol, int distance) {
        this.petrol = petrol;
        this.distance = distance;
    }
}

public class CircularTourProblem {

    static int findStartingPoint(PetrolPump[] arr) {
        int start = 0, deficit = 0, balance = 0;
        for (int i = 0; i < arr.length; i++) {
            balance += arr[i].petrol - arr[i].distance;
            if (balance < 0) {
                start = i + 1;
                deficit += balance;
                balance = 0;
            }
        }
        return (balance + deficit >= 0) ? start : -1;
    }

    public static void main(String[] args) {
        PetrolPump[] arr = { new PetrolPump(6, 4), new PetrolPump(3, 6), new PetrolPump(7, 3) };
        int start = findStartingPoint(arr);
        System.out.println((start == -1) ? "No solution" : "Start at pump " + start);
    }
}
