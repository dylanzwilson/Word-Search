/* Name: Puzzle.java
 * Author: Dylan Wilson
 * Purpose: Given a word search grid, can use find function
 * 			to search through the grid and find the given word
 * 			where each letter can be up, right, down, or left from
 * 			the previous letter. Uses a breadth-first search to find
 * 			the first letter starting from the given point. Uses a 
 * 			depth-first search to find the following letters from the
 * 			first letter.
 * */

import java.util.ArrayList;
public class Puzzle {
    private Grid grid;
    private int i;
    private String str;
    private Deque charDeque = new Deque(); //the order the correct letters were found

    //constructor--may be updated as necessary
    public Puzzle(Grid grid) {
    	this.grid = grid;
    	System.out.print(grid.toString());
    }

    //required method to be implemented
    //find "word" in the grid starting at location (r, c)
    //return the path as a String
    public String find(String word, int r, int c) {
    	str = word;
    	i = 0;
    	String answer = "";
    	
    	Deque visitedDeque = new Deque(); //stores nodes that have been visited to reset later
    	Deque deque = new Deque(); //deque for bfs
    	Loc curr = grid.getLoc(r, c);
    	deque.addToBack(curr);
    	curr.visited = true;
    	Loc temp = null; //used this to lower access counts
    	while (!deque.isEmpty()) {
    		try {
				curr = (Loc) deque.getFirst();
			} catch (EmptyDequeException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    		
    		//if curr value equals first letter of string, begins
    		//depth first search
    		if (curr.getVal().equals(String.valueOf(word.charAt(0)))) {
				boolean flag = false;
				try {
					flag = dfs(curr);
				} catch (EmptyDequeException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if (flag) {
					break;
				}
				try {
					charDeque.getLast();
				} catch (EmptyDequeException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				i--;
			}
    		
    		//top
			if (curr.row-1 >= 0 && !grid.getLoc(curr.row-1, curr.col).visited) {
				temp = grid.getLoc(curr.row-1, curr.col);
				deque.addToBack(temp);
				temp.visited = true;
				visitedDeque.addToBack(temp);
			}
			//right
			if (curr.col+1 < grid.size() && !grid.getLoc(curr.row, curr.col+1).visited) {
				temp = grid.getLoc(curr.row, curr.col+1);
				deque.addToBack(temp);
				temp.visited = true;
				visitedDeque.addToBack(temp);
			}
			//bottom
			if (curr.row+1 < grid.size() && !grid.getLoc(curr.row+1, curr.col).visited) {
				temp = grid.getLoc(curr.row+1, curr.col);
				deque.addToBack(temp);
				temp.visited = true;
				visitedDeque.addToBack(temp);
			}
			//left
			if (curr.col-1 >= 0 && !grid.getLoc(curr.row, curr.col-1).visited) {
				temp = grid.getLoc(curr.row, curr.col-1);
				deque.addToBack(temp);
				temp.visited = true;
				visitedDeque.addToBack(temp);
			}
    	}
    	
    	//sets all visited locations to unvisited to
    	//prepare for the next search
    	while (!visitedDeque.isEmpty()) {
    		Loc loc = null;
    		try {
				loc = (Loc) visitedDeque.getLast();
			} catch (EmptyDequeException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			loc.visited = false;
    	}
    	
    	//goes through the charDeque which stored the
    	//order the letters were found in
    	while (!charDeque.isEmpty()) {
    		Loc loc = null;
			try {
				loc = (Loc) charDeque.getFirst();
			} catch (EmptyDequeException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    		answer += "(" + loc.row + ", " + loc.col + ")";
    	}
    	return answer;
    }
    
    //depth first search. recurses through the search, using a
    //boolean flag to tell if a search has been completed.
    //if the flag is true, then it immediately exits the search
    private boolean dfs(Loc curr) throws EmptyDequeException {
    	i++;
    	charDeque.addToBack(curr);
    	//if the word has been completed
    	if (i >= str.length()) {
    		return true;
    	}
    	
    	//top
    	if (curr.row-1 >= 0 && 
		grid.getLoc(curr.row-1, curr.col).getVal().equals(String.valueOf(str.charAt(i)))) {
    		boolean flag = dfs(grid.getLoc(curr.row-1, curr.col));
    		if (flag) {
    			return flag;
    		}
    		i--;
    		charDeque.getLast();
    	}
    	//right
    	if (curr.col+1 < grid.size() && 
		grid.getLoc(curr.row, curr.col+1).getVal().equals(String.valueOf(str.charAt(i)))) {
    		boolean flag = dfs(grid.getLoc(curr.row, curr.col+1));
    		if (flag) {
    			return flag;
    		}
    		i--;
    		charDeque.getLast();
    	}
    	//bottom
    	if (curr.row+1 < grid.size() && 
		grid.getLoc(curr.row+1, curr.col).getVal().equals(String.valueOf(str.charAt(i)))) {
    		boolean flag = dfs(grid.getLoc(curr.row+1, curr.col));
    		if (flag) {
    			return flag;
    		}
    		i--;
    		charDeque.getLast();
    	}
    	//left
    	if (curr.col-1 >= 0 && 
		grid.getLoc(curr.row, curr.col-1).getVal().equals(String.valueOf(str.charAt(i)))) {
    		boolean flag = dfs(grid.getLoc(curr.row, curr.col-1));
    		if (flag) {
    			return flag;
    		}
    		i--;
    		charDeque.getLast();
    	}
    	
    	//if no followup letters were found, flag is set to false
    	return false;
    }
}
    
