package jp.co.metateam.library.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import jp.co.metateam.library.model.RentalManageDto;

import jp.co.metateam.library.repository.RentalManageRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RentalManageService {

    // 日付文字列の形式定義
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    private final RentalManageRepository rentalManageRepository;

    // 業務チェック用メソッド
    public void validateForCreate(RentalManageDto rentalManageDto, BindingResult bindingResult) {

        // 貸出予定日
        LocalDate rentalOn = LocalDate.parse(
                rentalManageDto.getExpectedRentalOn(),
                FORMATTER);

        // 返却予定日
        LocalDate returnOn = LocalDate.parse(
                rentalManageDto.getExpectedReturnOn(),
                FORMATTER);

        // 今日の日付
        LocalDate today = LocalDate.now();

        // ステータスが「2:返却済み」「3:キャンセル」の場合
        if (rentalManageDto.getStatus() == 2 || rentalManageDto.getStatus() == 3) {
            bindingResult.rejectValue(
                    "status",
                    "invalid.status",
                    "貸出登録時は、「2:返却済み」「3:キャンセル」以外を選択してください。");
        }

        // 返却予定日が貸出予定日より前の場合
        if (returnOn.isBefore(rentalOn)) {
            bindingResult.rejectValue(
                    "expectedReturnOn",
                    "invalid.returnDate",
                    "返却予定日は貸出予定日以降の日付を選択してください。");
        }

        // 貸出予定日が本日より後なのに「1:貸出中」の場合
        if (rentalOn.isAfter(today) && rentalManageDto.getStatus() == 1) {
            bindingResult.rejectValue(
                    "status",
                    "invalid.futureStatus",
                    "本日より後の日付で貸出登録を行う場合は、「0:貸出待ち」を選択してください。");
        }

        // 貸出予定日が本日より前なのに「0:貸出待ち」の場合
        if (rentalOn.isBefore(today) && rentalManageDto.getStatus() == 0) {
            bindingResult.rejectValue(
                    "status",
                    "invalid.pastStatus",
                    "本日より前の日付で貸出登録を行う場合は、「1:貸出中」を選択してください。");
        }

        int overlapCount = rentalManageRepository.countOverlapRental(
                rentalManageDto.getStockId(),
                rentalOn,
                returnOn);

        if (overlapCount > 0) {
            bindingResult.rejectValue(
                    "stockId",
                    "duplicate.rental",
                    "選択した期間はすでに貸出予定または貸出中のため、別の日付を選択してください。");
        }
    }

    public void create(RentalManageDto rentalManageDto) {
        // TODO DB登録処理
    }
}
