package com.example.chess.widgets;

import com.example.chess.bean.Chess;

public interface WinListener {
    void onNewWin(Chess.Type type);
}
