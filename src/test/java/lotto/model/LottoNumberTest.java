package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoNumberTest {

    // randomLottoNumber()
    @Test
    @DisplayName("무작위로 6개의 로또 번호를 뽑는 기능")
    void 무작위_6개_로또번호() {
        LottoNumber lottoNumber = new LottoNumber();

        // given -> 랜덤으로 뽑는거라서 이건 필요하지 않다.

        // when -> 메서드 호출. 반환값이 맞아야 한다.
        int[] result = lottoNumber.randomLottoNumber(); // 이건, 정상적으로 하는거니까 메서드를 불러서 그 값을 검증하면 된다.

        // then
        // 랜덤값을 받아오는거기에 특정한 숫자를 지정 할 수 없다
        // 그렇다면 그 외의 어떤게 맞아야 정상으로 뜨는지를 확인해봐야한다 (보통 예외 코드와 반대면 되지 않을까 싶다)
        assertThat(result).hasSize(6).doesNotHaveDuplicates();
        assertThat(Arrays.stream(result).allMatch(num -> num >= 1 && num <= 45)).isTrue(); // Java Stream API와 AssertJ가 같이 쓰인 경우다.
    }
    
    @Test
    @DisplayName("중복되는 숫자가 나오는 경우")
    void 중복_숫자() { // 선재 조건 -> 이렇게 하려면 코드에 01. 랜덤한 수를 뽑는 코드가 (생성자?)가 있어야 한다 / 02. 랜덤하지 않은거에 에러 코드를 던지는 예외처리가 있어야 한다.
        LottoNumber lottoNumber = new LottoNumber();

        // 예외 처리를 할때는 validate 쪽을 검증하는게 좋다. 그 메서드를 따로 빼고
        // 매개변수에 맞는 형식의 에러 매개변수 값을 여기에 작성한다
        // 밑에 예외처리 테스트 하는곳에 에러 매개변수를 넘기고, 그 값이 에러가 잘 나오는지 확인한다.

        int[] error = {1,2,3,3,5,6};

        assertThatThrownBy(() -> lottoNumber.validate(error)) // 메서드명을 생각해두지 않았다...! 나중에 변경되면 바꾸기!
                .isInstanceOf(IllegalArgumentException.class) // isInstanceOf : (특정한) 타입이 맞는지 확인하는 것
                .hasMessageContaining(""); // 에러 메세지는 다른 에러여도 나올 수 있으므로 '중복 에러'인지 확인하기 위해서 에러 메세지 확인하기
    }

    @Test
    @DisplayName("1~45외의 숫자가 나오는 경우")
    void 범위_이외의_숫자() {
        LottoNumber lottoNumber = new LottoNumber();

        int[] error = {0,1,2,3,4,47};

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }

    @Test
    @DisplayName("로또 번호에 음수가 있는 경우")
    void 로또_번호_음수가_있는_경우() {
        LottoNumber lottoNumber = new LottoNumber();

        int[] error = {1,2,-3,4,5,6};

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }


    // 같은 에러일때 여러 테스트코드를 작성하고 싶을때 -> 각각 하나씩 하는게 아니라 다른 방법들이 몇개 있는데, 지금 이거 하는거만으로도 3시간 가까이 하는중...ㅋ
    // 다음 주차때 적용해보자아아. 오늘은 그냥 따로 분리해야지!
    @Test
    @DisplayName("로또 번호가 6개보다 적은 경우")
    void 로또_번호_6개보다_적음() {
        LottoNumber lottoNumber = new LottoNumber();

        int[] error = {1,2,3,4,5};

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }

    @Test
    @DisplayName("로또 번호가 6개보다 많은 경우")
    void 로또_번호_6개보다_많음() {
        LottoNumber lottoNumber = new LottoNumber();

        int[] error = {1,2,3,4,5,6,7};

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }

    // randomBonusNumber()
    @Test
    @DisplayName("보너스 번호를 뽑는 기능")
    void 보너스_번호_뽑기() {
        LottoNumber lottoNumber = new LottoNumber();

        int result = lottoNumber.randomBonusNumber();

        assertThat(result).isBetween(1, 45);
    }

    @Test
    @DisplayName("1~45의 범위를 넘어가는 경우")
    void 범위_이외의_보너스_숫자() {
        LottoNumber lottoNumber = new LottoNumber();

        int error = 49;

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }

    @Test
    @DisplayName("보너스 숫자가 음수인 경우")
    void 보너스_숫자_음수() {
        LottoNumber lottoNumber = new LottoNumber();

        int error = -3;

        assertThatThrownBy(() -> lottoNumber.validate(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }

    @Test
    @DisplayName("당첨번호와 중복이 되는 번호를 뽑는 경우")
    void 로또번호_보너스번호_중복() {
        LottoNumber lottoNumber = new LottoNumber();

        int[] lottoNumbers = {1,2,3,4,5,6};
        int error = 5;

        assertThatThrownBy(() -> lottoNumber.validate(lottoNumbers, error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("");
    }
}