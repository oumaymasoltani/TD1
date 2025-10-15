public class Robot {


    int X,Y;
    char Orientation;

    Robot() {
        X = 0;
        Y = 0;
        Orientation = 'N';
    }
    void TournerDroite() {
        switch (Orientation) {
            case 'N': Orientation = 'E'; break;
            case 'E': Orientation = 'S'; break;
            case 'S': Orientation = 'O'; break;
            case 'O': Orientation = 'N'; break;
        }
    }
    void Avancer() {
        Avancer(1);
    }
    void Avancer(int NbPas) {
        switch (Orientation) {
            case 'N': Y += NbPas; break;
            case 'S': Y -= NbPas; break;
            case 'E': X += NbPas; break;
            case 'O': X -= NbPas; break;
        }
    }
    void Afficher() {
        System.out.println("Position: (" + X + ", " + Y + ")  Orientation: " + Orientation);
    }

}
