import java.io.*;
import java.util.*;

/**
 *
 * Class implement Game, i.e. the game we play.
 * @author CHIU Ka Ho
 *
 */

public class Game {
	private Map gameMap;
	private Player gamePlayer;
	private boolean isValidMap = true;
	private int gameScore = -1;
	private HashSet<Pokemon> allPokemon;
	private HashSet<Station> allStation;
	private File outputFile;
	private static boolean i = true;
	private static ArrayList<Character> cellCharacters;

	static  {
		cellCharacters = new ArrayList<Character>();
		cellCharacters.add('#');
		cellCharacters.add(' ');
		cellCharacters.add('B');
		cellCharacters.add('D');
		cellCharacters.add('S');
		cellCharacters.add('P');
	}

	/**
	 * Dummy default constructor.
	 */
	public Game() {

	}

	/**
	 * Method for reading in a File and initialize the game according to it.
	 * @param inputFile The File we read in.
	 * @throws Exception when File input meets problem.
	 */
	public void initialize(File inputFile) throws Exception{
		BufferedReader br = new BufferedReader(new FileReader(inputFile));

		// Read the first of the input file
		String line = br.readLine();
		int M = Integer.parseInt(line.split(" ")[0]);
		int N = Integer.parseInt(line.split(" ")[1]);
		
		// TODO: define a map
		gameMap = new Map(M, N);
		
		// Read the following M lines of the Map
		for (int i = 0; i < M; i++) {
			line = br.readLine();
			
			// TODO: Read the map line by line
			for (int charIndex=0; charIndex<line.length(); charIndex++) {
				if (!cellCharacters.contains(line.charAt(charIndex))) {
					isValidMap = false;
					br.close();
					return;
				}
				switch (line.charAt(charIndex)) {
					case ' ':
						gameMap.placeCell(i,charIndex,new EmptyCell(i,charIndex));
						break;
					case '#':
						gameMap.placeCell(i,charIndex,new WallCell(i,charIndex));
						break;
					case 'P':
						gameMap.placeCell(i,charIndex,new Pokemon(i,charIndex));
						break;
					case 'S':
						gameMap.placeCell(i,charIndex,new Station(i,charIndex));
						break;
					case 'B':
						gameMap.setStartCell(new Cell(i,charIndex));
						break;
					case 'D':
						gameMap.setEndCell(new Cell(i,charIndex));
						break;
				}
			}
		}

		// TODO:
		// Find the number of stations and pokemons in the map 
		// Continue read the information of all the stations and pokemons by using br.readLine();
		int numPokemon = gameMap.countNumPokemon();
		int numStation = gameMap.countNumStation();
		allPokemon = new HashSet<Pokemon>();
		for (int i=0; i<numPokemon; ++i) {
			line = br.readLine();
			String[] pokemonAttributes = line.split(",");
			if (pokemonAttributes.length!=6) {
				isValidMap = false;
				br.close();
				return;
			}
			int rowPokemon = Integer.parseInt(pokemonAttributes[0].substring(pokemonAttributes[0].indexOf("<") + 1).trim());
			int colPokemon = Integer.parseInt(pokemonAttributes[1].substring(0, pokemonAttributes[1].indexOf(">")).trim());
			if (!(gameMap.getCell(rowPokemon,colPokemon) instanceof Pokemon)) {
				isValidMap = false;
				br.close();
				return;
			}
			Pokemon currentPokemon = (Pokemon)gameMap.getCell(rowPokemon,colPokemon);
			currentPokemon.setName(pokemonAttributes[2].trim());
			currentPokemon.setType(pokemonAttributes[3].trim());
			currentPokemon.setCombatPower(Integer.parseInt(pokemonAttributes[4].trim()));
			currentPokemon.setRequiredBallsToCatch(Integer.parseInt(pokemonAttributes[5].trim()));
			allPokemon.add(currentPokemon);
		}
		allStation = new HashSet<Station>();
		for (int i = 0; i<numStation; ++i) {
			line = br.readLine();
			String[] stationAttributes = line.split(",");
			if (stationAttributes.length!=3) {
				isValidMap = false;
				br.close();
				return;
			}
			int rowStation = Integer.parseInt(stationAttributes[0].substring(stationAttributes[0].indexOf("<") + 1).trim());
			int colStation = Integer.parseInt(stationAttributes[1].substring(0, stationAttributes[1].indexOf(">")).trim());
			if (!(gameMap.getCell(rowStation,colStation) instanceof Station)) {
				isValidMap = false;
				br.close();
				return;
			}
			Station currentStation = (Station)gameMap.getCell(rowStation,colStation);
			currentStation.setProvidedBalls(Integer.parseInt(stationAttributes[2].trim()));
			allStation.add(currentStation);
		}
		br.close();
	}

	private void start() throws Exception{
		Cell startCell = gameMap.getStartCell();
		Cell endCell = gameMap.getEndCell();
		int numRows = gameMap.getNumRows();
		int numCols = gameMap.getNumCols();
		boolean[][][] visitedFrom = new boolean[numRows][numCols][5];
		Player currentPlayer = new Player(startCell);
		gameScore = -1;
		currentPlayer.passCell(startCell);
		updateGame(startCell, endCell, currentPlayer, visitedFrom);
	}

	private void updateGame(Cell startCell, Cell endCell, Player currentPlayer, boolean[][][] visitedFrom) throws Exception{
		if (startCell.equals(endCell)) {
			int score = currentPlayer.getScore();
			if (gameScore==-1 || score>gameScore) {
				gamePlayer = new Player(currentPlayer);
				gameScore = score;
				output(outputFile);
				return;
			}
		}
		else {
			if (i && gamePlayer!=null) {
				int score = currentPlayer.getScore();
				int totalScore = 0;
				HashSet<String> typeSet = currentPlayer.getCaughtPokemonTypes();
				int gameMaxCombatPower = 0;
				int currentPlayerMaxCombatPower = currentPlayer.getMaxCombatPower();
				for (Pokemon currentPokemon : allPokemon) {
					if (!currentPlayer.getPokemonCaught(currentPokemon)) {
						int currentScore = 5;
						if (!typeSet.contains(currentPokemon.getType()))
							currentScore += 10;
						if (currentScore - currentPokemon.getRequiredBallsToCatch() + ((currentPokemon.getCombatPower() > currentPlayerMaxCombatPower) ? (currentPokemon.getCombatPower() - currentPlayerMaxCombatPower) : 0) > 0) {
							totalScore += currentScore - currentPokemon.getRequiredBallsToCatch();
							if (currentPokemon.getCombatPower() > currentPlayerMaxCombatPower)
								currentPlayerMaxCombatPower = currentPokemon.getCombatPower();
						}
					}
				}
				for (Station currentStation : allStation) {
					if (!currentPlayer.getStationVisited(currentStation))
						totalScore += currentStation.getProvidedBalls();
				}
				if (gameMaxCombatPower > currentPlayerMaxCombatPower)
					totalScore += gameMaxCombatPower - currentPlayerMaxCombatPower;
				if (score + totalScore - startCell.compareTo(gameMap.getEndCell()) <= gameScore)
					return;
			}

			int[][] offset = new int[][]{{1, 0, -1, 0}, {0, 1, 0, -1}};
			List<Pokemon> pokemonList = gameMap.getPokemonList();
			List<Station> stationList = gameMap.getStationList();
			ArrayList<Cell> cellList = new ArrayList<>();
			HashMap<Integer, Integer> diffMap = new HashMap<>();

			// consider Up, Down, Left and Right Cell
			for (int i=0; i<4; ++i)
				cellList.add(new Cell(startCell.getRow() + offset[0][i], startCell.getCol()+offset[1][i]));
			for (Station currentStation : stationList) {
				if (!currentPlayer.getStationVisited(currentStation)) {
					for (int i=0; i<4; ++i) {
						int diff = cellList.get(i).compareTo(currentStation); // difference between four cell and the found stations
						if (!diffMap.containsKey(i))
							diffMap.put(i, diff);
						else if (diffMap.get(i)>diff)
							diffMap.put(i, diff);
					}
				}
			}
			for (Pokemon currentPokemon : pokemonList) {
				if (!currentPlayer.getPokemonCaught(currentPokemon)) {
					for (int i=0; i<4; ++i) {
						int diff = cellList.get(i).compareTo(currentPokemon); // difference between four cell and the caught pokemons
						if (!diffMap.containsKey(i))
							diffMap.put(i, diff);
						else if (diffMap.get(i)>diff)
							diffMap.put(i, diff);
					}
				}
			}
			for (int i=0; i<4; ++i) {
				int diff= cellList.get(i).compareTo(gameMap.getEndCell()); // difference between four cell and the end zone
				if (!diffMap.containsKey(i))
					diffMap.put(i, diff);
				else if (diffMap.get(i)>diff)
					diffMap.put(i, diff);

			}
			ArrayList<Cell> surroundCellList = new ArrayList<>();
			for (int i=0; i<4; ++i)
				surroundCellList.add(new Cell(diffMap.get(i), i));
			Collections.sort(surroundCellList);
			int[][] sortedOffset = new int[2][4];
			for (int i=0; i<4; ++i) {
				sortedOffset[0][i] = offset[0][((Cell)surroundCellList.get(i)).getCol()];
				sortedOffset[1][i] = offset[1][((Cell)surroundCellList.get(i)).getCol()];
			}
			int[] sortedRows = sortedOffset[0];
			int[] sortedCols = sortedOffset[1];
			for (int i=0; i<sortedRows.length; ++i) {
				int sum = (sortedRows[i]<<1)+sortedCols[i]+2;
				if (!gameMap.notInsideMap(startCell.getRow()+sortedRows[i], startCell.getCol()+sortedCols[i]) && !(gameMap.getCell(startCell.getRow()+sortedRows[i], startCell.getCol()+sortedCols[i]) instanceof WallCell) && !visitedFrom[startCell.getRow()][startCell.getCol()][sum]) {
					Cell newCell = gameMap.getCell(startCell.getRow()+sortedRows[i], startCell.getCol()+sortedCols[i]);
					String situation = currentPlayer.getCaughtPokemonAndPassedStation();
					if (!currentPlayer.endPointContainsPokemonAndStation(newCell, situation)) {
						visitedFrom[startCell.getRow()][startCell.getCol()][sum] = true;
						currentPlayer.addInSituationForEnd(newCell, situation);
						if (currentPlayer.passCell(newCell) && newCell instanceof Pokemon && currentPlayer.getIsPokemonLeft()) {
							boolean[][][] newVisitedFrom = new boolean[gameMap.getNumRows()][gameMap.getNumCols()][5];
							updateGame(newCell, endCell, currentPlayer, newVisitedFrom);
						}
						else {
							updateGame(newCell, endCell, currentPlayer, visitedFrom);
						}
						currentPlayer.deleteSituationForEnd(newCell, situation);
						currentPlayer.reInitialize();
						visitedFrom[startCell.getRow()][startCell.getCol()][sum] = false;
					}
				}
			}
		}
	}

	private void output(File outputFile) throws Exception {
		BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
		bw.write(gamePlayer.getScore() +"\n");
		bw.write(gamePlayer.getNumBalls() +":"+gamePlayer.getNumCaughtPokemon()+":" + gamePlayer.getNumCaughtPokemonTypes()+":"+gamePlayer.getMaxCombatPower()+"\n");
		List<Cell> passedCellList = gamePlayer.getPassedCells();
		for (int i=0; i<passedCellList.size()-1; ++i)
			bw.write(passedCellList.get(i).toString() +"->");
		bw.write(passedCellList.get(passedCellList.size()-1).toString());
		bw.close();
	}

	/**
	 * Main function.
	 * @param args Arguments we passed to run.
	 * @throws Exception When File input or output meets problem.
	 */
	public static void main(String[] args) throws Exception{
		File inputFile = new File("./sampleInput.txt");
		File outputFile = new File("./sampleOut.txt");
		
		if (args.length > 0) {
			inputFile = new File(args[0]);
		} 

		if (args.length > 1) {
			outputFile = new File(args[1]);
		}
		
		// TODO:
		// Read the configures of the map and pokemons from the file inputFile
		// and output the results to the file outputFile
		Game game = new Game();
		game.outputFile = outputFile;
		game.initialize(inputFile);
		if (!game.isValidMap) {
			System.err.println("Input map invalid, please check whether the map is composed of the specified cells \nor whether the posisions of Pokemons and Supply Stations are in consistent with the map.");
		} else { // start the game
			game.start();
		}
		game.output(outputFile);
	}
}
