package comp1110.lab6;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.stage.Screen;
import javafx.stage.Stage;

import static javafx.scene.paint.Color.GREEN;
import static javafx.scene.paint.Color.LIGHTGREY;

public class Board extends Application {
    public Triangle[] T;
    public Triangle highlighted = null;
    public static void main(String[] args) {
        launch(args);
    }
    class Triangle extends Polygon{
        private double x;
        private double y;
        public Triangle(double x, double y, double side){
            super(0,-Math.sqrt((side*side)-(((side/2)*(side/2))))/2,
                    side/2,Math.sqrt((side*side)-(((side/2)*(side/2))))/2,
                    -side/2,Math.sqrt((side*side)-(((side/2)*(side/2))))/2);
            //super(x,y-(Math.sqrt(side*side-((side/2)*(side/2)))/2),(x-side/2),y+(Math.sqrt(side*side-((side/2)*(side/2)))/2),(x+side/2),y+(Math.sqrt(side*side-((side/2)*(side/2)))/2));
            this.setLayoutX(x);
            this.setLayoutY(y);
            this.setFill(Color.LIGHTGREY);
            this.x=x;
            this.y=y;
        }
        private double distance(double x, double y){
            double a = Math.sqrt(((this.getLayoutX()-x)*(this.getLayoutX()-x))+((this.getLayoutY()-y)*(this.getLayoutY()-y)));
            return a;
        }
    }

    class DraggableTriangle extends Triangle{
        Board board;
        private double mousex;
        private double mousey;
        private double x1;
        private double y1;
        public DraggableTriangle(double x, double y, double size, Board board) {
            super(x, y, size);
            this.x1=x;
            this.y1=y;
            this.setFill(Color.RED);
            this.board = board;
            this.toFront();
            this.setOnMousePressed(e -> {
                this.mousex=e.getSceneX();
                this.mousey=e.getSceneY();
            });
            this.setOnMouseDragged(e -> {
                double xmove = e.getSceneX() - mousex;
                double ymove = e.getSceneY() - mousey;
                this.setLayoutX(xmove+this.x1);
                this.setLayoutY(ymove+this.y1);
                this.toFront();
                this.board.highlightNearestTriangle(xmove+x1,ymove+y1);
            });
            this.setOnMouseReleased(e ->{
                this.setRotate(this.board.highlighted.getRotate());
                //System.out.println(this.board.highlighted.getLayoutX());
                this.setLayoutX(this.board.highlighted.getLayoutX());
                this.setLayoutY(this.board.highlighted.getLayoutY());
                this.x1=this.getLayoutX();
                this.y1=this.getLayoutY();
            });
        }
    }
    public Triangle findNearestTriangle(double x, double y){
        int a = 0;
        for(int i = 1; i<this.T.length ; i++){
            if(T[a].distance(x,y)>T[i].distance(x,y)){
                a=i;
            }
        }
        //System.out.println(T[0].getLayoutX());
        return T[a];
       // Triangle[] t1 = new Triangle[1];
       // Boolean a = true;
        //for(Triangle t : this.T){
        //    if(a){
        //        a=false;
        //        t1[0]=t;
        //    }
        //    else if(t.distance(x,y)<t1[0].distance(x,y)){
        //        t1[0]=null;
        //        t1[0]=t;
       //     }
      //  }
       // return t1[0];
    }

    public void highlightNearestTriangle(double x, double y){
        Triangle t = this.findNearestTriangle(x,y);
        if(this.highlighted!=null && this.highlighted!= t){
            this.highlighted.setFill(LIGHTGREY);
        }
        this.highlighted = t;
        this.highlighted.setFill(GREEN);
    }

    @Override
    public void start(Stage primarystage) throws Exception {
        primarystage.setTitle("Board");

        //additional

        //Polygon P1 = new Polygon(100,0,200,86.6*2,0,86.6*2);
        // Polygon P2 = new Polygon(0.0, -86.6,100.0, 86.6,-100.0, 86.6);
        //P1.setFill(Color.LIGHTGREY);

        //Triangle P1 = new Triangle(300,259.5,200);
        this.T = new Triangle[15];
        //Triangle[] T = new Triangle[15];
        double Yline = 173.2;
        int Xinterval = 600/(7-1);
        double intY = 173/2;
        double intX = 100;
        int countX =0;
        for(int i = 0; i<T.length ; i++){
            Triangle tri = new Triangle(intX+(countX*Xinterval),intY,196);
            if(countX%2!=0){
                tri.setRotate(180);
                T[i]= tri;
            }
            else{
                T[i]=tri;
            }
            countX+=1;
            if(countX==5){
                intY+=Yline;
                countX=0;
            }
        }
        //Group layout = new Group(P1);
        Group layout = new Group();
        DraggableTriangle D1 = new DraggableTriangle(300,260,200,this);
        for(Triangle t : T){
            layout.getChildren().add(t);
        }
        layout.getChildren().add(D1);

        Scene scene = new Scene(layout,600,519);

        //double centerX = scene.getWidth() / 2;
        //double centerY = scene.getHeight() / 2;
        //P1.setLayoutX(300-100);
        //P1.setLayoutY(259.5-86.6);
        //P2.setLayoutX(centerX);
        //P2.setLayoutY(centerY);





        primarystage.setScene(scene);
        primarystage.show();

    }

}
