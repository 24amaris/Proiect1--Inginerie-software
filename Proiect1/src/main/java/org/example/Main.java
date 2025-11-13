package org.example;

import board.Board;
import scene.*;
import character.*;
import command.MoveCommand;
import render.TextRenderStrategy;

public class Main {
    public static void main(String[] args) {
        Board board = Board.getInstance(50, 50);

        HouseFactory factory = new EuropeanHouseFactory();

        House house1 = factory.createHouse("H1", 5, 5, 3, 3);
        board.addObject(house1);

        Human h1 = new Human("C1", 0, 0, 1, 1, 30, "Swordsmanship");
        Elf e1 = new Elf("C2", 0, 0, 1, 1, 120, "Archery");
        board.addObject(h1);
        board.addObject(e1);

        Group group1 = new Group("G1", 10, 10);
        group1.addMember(h1);
        group1.addMember(e1);
        board.addObject(group1);

        board.render(new TextRenderStrategy());

        MoveCommand move = new MoveCommand(group1, 6, 6);
        move.execute();

        board.render(new TextRenderStrategy());
    }
}