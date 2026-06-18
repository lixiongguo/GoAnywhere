package com.example.chess.bean;

import android.graphics.Color;

/**
 * 白棋
 * Created by xuyougen.
 */
public final class WhiteChess extends Chess {

    public WhiteChess(int rowPosition, int columnPosition) {
        super(rowPosition, columnPosition);
    }

    @Override
    public Type getChessType() {
        return Type.WHITE;
    }

    @Override
    public int getFillColor() {
        return Color.WHITE;
    }

    @Override
    public int getStrokeColor() {
        return Color.BLACK;
    }

}
