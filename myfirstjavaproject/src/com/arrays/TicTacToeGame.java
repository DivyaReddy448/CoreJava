package com.arrays;

import java.util.Scanner;

public class TicTacToeGame {
	static char[][] board = new char[3][3];
	static char player = 'X';
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';
			}
		}
		System.out.println("start the game !!!!!!!");
		while (true) {
			printBoard();
			System.out.println(player + "'S turn");
			System.out.println("enter row between (0-2)");
			int row = sc.nextInt();
			System.out.println("enter column between (0-2)");
			int column = sc.nextInt();
			System.out.println("(" + row + "," + column + ")");
			if (row < 0 || row > 2 || column < 0 || column > 2 || board[row][column] != ' ') {
				System.out.println("invalid ");
				continue;

			}
			board[row][column] = player;
			if (checkWinner()) {
				System.out.println(player + "is winner");
				printBoard();
				break;
			}
			if(isBoardFull()) {
				System.out.println("board is full game over");
				printBoard();
				break;
			}
			player = (player == 'X') ? 'O' : 'X';

		}

	}

	static void printBoard() {
		System.out.println("-------");
		for (int i = 0; i < board.length; i++) {
			System.out.print("|");

			for (int j = 0; j < board.length; j++) {
				System.out.print(board[i][j] + "|");
			}
			System.out.println();
			System.out.println("-------");

		}

	}

	static boolean checkWinner() {
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;

			}
		}
		for (int i = 0; i < board.length; i++) {
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
		}
		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}
		return false;

	}

	static boolean isBoardFull() {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				if(board[i][j] == ' '){
					return false;
				}
			}

		}
		return true;
	}

}

