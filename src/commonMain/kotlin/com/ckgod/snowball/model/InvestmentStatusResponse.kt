package com.ckgod.snowball.model

import kotlinx.serialization.Serializable

@Serializable
data class InvestmentStatusResponse(
    val ticker: String = "",                    // 티커명 (예: TQQQ)
    val fullName: String? = null,                 // 종목 풀네임
    val currentPrice: Double = 0.0,              // 현재가
    val dailyChangeRate: Double = 0.0,           // 전일 대비 등락률 (%)
    val isDayMarket: Boolean = false,            // 현재가가 주간거래(데이마켓) 시세 기준인지 여부

    // 전략 상태
    val tValue: Double = 0.0,                    // 현재 T값
    val totalDivision: Int = 40,                // 전체 분할 수 (예: 40)
    val starPercent: Double = 15.0,               // 별 % (소수점 2자리)
    val phase: TradePhase = TradePhase.FIRST_HALF,                     // 현재 구간 (전반전, 후반전 등)

    // 내 계좌 상태
    val avgPrice: Double = 0.0,                  // 평균 단가
    val quantity: Int = 0,                     // 보유 수량
    val profitRate: Double = 0.0,                // 수익률 % (소수점 2자리)
    val profitAmount: Double = 0.0,              // 평가 손익 금액
    val oneTimeAmount: Double = 0.0,             // 1회 매수액
    val totalInvested: Double = 0.0,             // 누적 투자 금액
    val realizedProfit: Double = 0.0,            // 총 실현 손익

    // 환율
    val exchangeRate: Double? = 0.0,              // 환율
    val capital: Double = 0.0,                    // 원금
    val nextSellStarPrice: Double = 0.0,         // 다음 별% 매도 가격
    val nextSellTargetPrice: Double = 0.0,       // 다음 지정가% 매도 가격
    val nextBuyStarPrice: Double = 0.0,          // 다음 별% 매수 가격
)

enum class TradePhase(val displayName: String) {
    FIRST_HALF("전반전"),
    BACK_HALF("후반전"),
    QUARTER_MODE("쿼터모드"),
    EXHAUSTED("리버스모드"), // 이름은 서버·구버전 앱 호환 때문에 그대로 둔다. v4 에서는 리버스모드를 뜻한다
    UNKNOWN("알 수 없음");
}