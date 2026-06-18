package com.example.chess.bean;

import android.graphics.Color;

/**
 * 黑棋
 * Created by xuyougen.
 */
public final class BlackChess extends Chess {

    public BlackChess(int rowPosition, int columnPosition) {
        super(rowPosition, columnPosition);
    }

    @Override
    public Type getChessType() {
        return Type.BLACK;
    }

    @Override
    public int getFillColor() {
        return Color.BLACK;
    }

    @Override
    public int getStrokeColor() {
        return Color.BLACK;
    }
}
