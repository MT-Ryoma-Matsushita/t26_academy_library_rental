package jp.co.metateam.library.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.metateam.library.model.RentalManageDto;
import lombok.extern.log4j.Log4j2;

import jp.co.metateam.library.service.RentalManageService;
import lombok.RequiredArgsConstructor;

/**
 * 貸出管理関連クラスß
 */
@RequiredArgsConstructor //コンストラクタを自動生成(引数:finalフィールド)
@Log4j2
@Controller
public class RentalManageController {

    /**
     * 貸出一覧画面初期表示
     * 
     * @param model
     * @return
     */
    //このクラスでRentalManageServiceを使う宣言
    private final RentalManageService rentalManageService;

    @GetMapping("/rental/index")
    public String index(Model model) {
        // 貸出管理テーブルから全件取得
        // 貸出一覧画面に渡すデータをmodelに追加
        // 貸出一覧画面に遷移
        return "/rental/index";
    }

    // 貸出登録画面を開く処理(画面表示の準備)
    @GetMapping("/rental/add")
    public String add(Model model) {
        model.addAttribute("rentalManageDto", new RentalManageDto()); // 画面で使う空のDTOの用意
        setPulldown(model);
        return "rental/add";
    }

    // 保存ボタン押下後の処理(入力されたデータを受け取る)
    @PostMapping("/rental/add")
    public String create(
            @Validated @ModelAttribute("rentalManageDto") RentalManageDto rentalManageDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            setPulldown(model);
            return "rental/add";
        }

        // Serviceに貸出登録用の業務チェックのお願い
        rentalManageService.validateForCreate(rentalManageDto, bindingResult);

        if (bindingResult.hasErrors()) {
            setPulldown(model);
            return "rental/add";
        }

        // Serviceに貸出データ登録のお願い(DTO→Entity変換、DB登録)
        rentalManageService.create(rentalManageDto);

        return "redirect:/rental/index";

    }

    // プルダウン用データを画面へ渡す共通処理
    private void setPulldown(Model model) {
        model.addAttribute("accounts", new ArrayList<>());
        model.addAttribute("stockList", new ArrayList<>());
        model.addAttribute("rentalStatus", new ArrayList<>());
    }
}
