package com.demanxier.hangman.model;

import com.demanxier.hangman.exception.GameIsFinishedException;
import com.demanxier.hangman.exception.LetterAlreadyInputtedException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class HangmanGame {

    private final static int HANGMAN_INITIAL_LINE_LENGTH = 9;
    private final static int HANGMAN_INITIAL_LINE_LENGTH_LINE_SEPARATOR = 10;

    private final int lineSize;
    private final int hangmanInitialSize;
    private final List<HangmanChar> hangmanPaths;
    private final List<HangmanChar> characters;
    private final List<Character> failAttempts = new ArrayList<>();

    private String hangman;
    private HangmanGameStatus hangmanStatus;

    public HangmanGame(final List<HangmanChar> letters){
        var whiteSpaces = " ".repeat(letters.size());
        var letterSpaces = "-".repeat(letters.size());
        lineSize = HANGMAN_INITIAL_LINE_LENGTH_LINE_SEPARATOR + whiteSpaces.length();
        this.hangmanStatus = HangmanGameStatus.PENDING;
        this.hangmanPaths = buildHangmanPathsPositions();
        buildHangmanDesign(whiteSpaces, letterSpaces);
        this.characters = this.setCharactersSpacesPositionInGame(letters, whiteSpaces.length());
        this.hangmanInitialSize = hangman.length();
    }

    public void inputCharacters(final char character) {
        if(hangmanStatus != HangmanGameStatus.PENDING) {
            var message = this.hangmanStatus == HangmanGameStatus.WIN ?
                    "Parabéns você ganhou!" : "Você perdeu, tente novamente";
            throw new GameIsFinishedException(message);
        }

        var found = this.characters.stream()
                .filter(x -> x.getCharacter() == character)
                .toList();



        if(failAttempts.contains(character)) {
            throw new LetterAlreadyInputtedException("A letra '" + character + "' já foi informada");
        }

        if(found.isEmpty()){
            failAttempts.add(character);
            if(failAttempts.size() >= 6) {
                this.hangmanStatus = HangmanGameStatus.LOSE;
            }

            rebuildHangman(this.hangmanPaths.removeFirst());
            return;
        }

        if(found.getFirst().isVisible()){
            throw new LetterAlreadyInputtedException("A letra '" + characters + "' já foi informada");
        }

        this.characters.forEach(c -> {
            if(c.getCharacter() == found.getFirst().getCharacter()){
                c.enableVisibility();
            }
        });

        if(characters.stream().noneMatch(HangmanChar::isInVisible)){
            this.hangmanStatus = HangmanGameStatus.WIN;
        }

        rebuildHangman(found.toArray(HangmanChar[]::new));
    }

    private List<HangmanChar> setCharactersSpacesPositionInGame(final List<HangmanChar> characters, final int whiteSpacesAmount) {
        final var LINE_LETTER = 6;
        for(int i = 0; i < characters.size(); i++){
            characters.get(i).setPosition(this.lineSize * LINE_LETTER + HANGMAN_INITIAL_LINE_LENGTH + i);
        }
        return characters;
    }

    private void rebuildHangman(final HangmanChar... hangmanChars) {
        var hangmanBuilder = new StringBuilder(this.hangman);
        Stream.of(hangmanChars).forEach(
                h -> hangmanBuilder.setCharAt(h.getPosition(), h.getCharacter())
        );
        var failMessage = this.failAttempts.isEmpty() ? "" : "Tentativas" + this.failAttempts;
        this.hangman = hangmanBuilder.substring(0, hangmanInitialSize) + failMessage;
    }

    private List<HangmanChar> buildHangmanPathsPositions(){
        final var HEAD_LINE = 3;
        final var BODY_LINE = 4;
        final var LEGS_LINE = 5;

        return new ArrayList<>(List.of(
                new HangmanChar('0', this.lineSize * HEAD_LINE + 6),
                new HangmanChar('|', this.lineSize * BODY_LINE + 6),
                new HangmanChar('/', this.lineSize * BODY_LINE + 5),
                new HangmanChar('\\', this.lineSize * BODY_LINE + 7),
                new HangmanChar('/', this.lineSize * LEGS_LINE + 5),
                new HangmanChar('\\', this.lineSize * LEGS_LINE + 7)
        ));
    }

    private void buildHangmanDesign(final String whiteSpaces, final String letterSpaces) {
        this.hangman = "  -----  " + whiteSpaces + System.lineSeparator() +
                       "  |   |  " + whiteSpaces + System.lineSeparator() +
                       "  |   |  " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "  |      " + whiteSpaces + System.lineSeparator() +
                       "=========" + letterSpaces + System.lineSeparator();
    }


    public HangmanGameStatus getHangmanStatus() {
        return hangmanStatus;
    }

    @Override
    public String toString() {
        return this.hangman;
    }
}
