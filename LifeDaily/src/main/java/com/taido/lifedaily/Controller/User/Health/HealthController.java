package com.taido.lifedaily.Controller.User.Health;

import com.taido.lifedaily.Model.BodyWeight;
import com.taido.lifedaily.Model.MenstrualCycle;
import com.taido.lifedaily.Model.WaterIntake;
import com.taido.lifedaily.Service.User.health.BodyWeightService;
import com.taido.lifedaily.Service.User.health.MenstrualCycleService;
import com.taido.lifedaily.Service.User.health.WaterIntakeService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping({"/user/health", "/user/health/home"})
public class HealthController {
    private final WaterIntakeService waterIntakeService;
    private final BodyWeightService bodyWeightService;
    private final MenstrualCycleService menstrualCycleService;

    public HealthController(WaterIntakeService waterIntakeService, BodyWeightService bodyWeightService, MenstrualCycleService menstrualCycleService) {
        this.waterIntakeService = waterIntakeService;
        this.bodyWeightService = bodyWeightService;
        this.menstrualCycleService = menstrualCycleService;
    }

    @GetMapping("")
    public String redirectHome(Model model,
                               @RequestParam(required = false) String MenstrualCycleError,
                               @RequestParam(required = false) String MenstrualCycleMess){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // view water intake
        model.addAttribute("waterIntakeToday", waterIntakeService.getWaterIntakeToday(authentication.getName()));

        // view weight
        model.addAttribute("weightNearestDate", bodyWeightService.getBodyWeightByUserIdAndNearestDate(authentication.getName()));

        // view menstrual cycle
        model.addAttribute("menstrualCycleNearestDate", menstrualCycleService.getDayByMenstrualCycle(authentication.getName()));


        // water add
        model.addAttribute("waterIntakeAdd", new WaterIntake());

        // weight add
        model.addAttribute("bodyWeightAdd", new BodyWeight());

        // menstrual_cycles add
        model.addAttribute("menstrualCycleAdd", new MenstrualCycle());

        // error message
        if(MenstrualCycleError != null){
            switch ( MenstrualCycleError ){
                case "menstrualCycleStartDateAfterEndDate":
                    model.addAttribute("MenstrualCycleError", "Ngày kết thúc không được trước ngày bắt đầu");
                    break;
                default:
                    model.addAttribute("MenstrualCycleError", "");
            }
        }

        // mess
        if(MenstrualCycleMess != null){
            switch ( MenstrualCycleMess ){
                case "menstrualCycleUpdatedSuccessfully":
                    model.addAttribute("MenstrualCycleMess", "Cập nhật thành công");
                    break;
                case "menstrualCycleAddedSuccessfully":
                    model.addAttribute("MenstrualCycleMess", "Thêm thành công");
                    break;
                default:
                    model.addAttribute("MenstrualCycleMess", "");
            }
        }

        return "user/health/health";
    }

    @PostMapping("/water-intake/add")
    public String addWaterIntake(@ModelAttribute("waterIntakeAdd") WaterIntake waterIntake) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Set user và ngày
        waterIntake.setUser(waterIntakeService.getUserByUsername(authentication.getName()));
        waterIntake.setDate(LocalDate.now());

        // Lấy bản ghi hiện tại (nếu có)
        WaterIntake todayRecord = waterIntakeService.getWaterIntakeToday(authentication.getName());

        if (todayRecord != null) {
            // Nếu đã có -> cộng dồn lượng nước
            waterIntake.setAmountMl(todayRecord.getAmountMl() + waterIntake.getAmountMl());
            waterIntake.setId(todayRecord.getId());
        }

        waterIntakeService.save(waterIntake);

        return "redirect:/user/health";
    }

    @PostMapping("/body-weight/add")
    public String addBodyWeight(@ModelAttribute("bodyWeightAdd") BodyWeight bodyWeight) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var user = bodyWeightService.getUserByUsername(authentication.getName());

        bodyWeight.setUser(user);

        BodyWeight todayRecord = bodyWeightService.getBodyWeightByUserIdAndNearestDate(authentication.getName());

        if (todayRecord.getId()!=null && todayRecord.getDate().equals(bodyWeight.getDate())) {
            // update bản ghi cũ
            BodyWeight existing = new BodyWeight();
            existing.setId(todayRecord.getId());
            existing.setUser(user);
            existing.setDate(bodyWeight.getDate());
            existing.setWeightKg(bodyWeight.getWeightKg());
            bodyWeightService.save(existing);
        } else {
            // thêm mới
            bodyWeightService.save(bodyWeight);
        }

        return "redirect:/user/health";
    }

    @PostMapping("/menstrual-cycle/add")
    public String addMenstrualCycle(@ModelAttribute("menstrualCycleAdd") MenstrualCycle menstrualCycle) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(menstrualCycle.getEndDate().isBefore(menstrualCycle.getStartDate())){
            return "redirect:/user/health?MenstrualCycleError=menstrualCycleStartDateAfterEndDate";
        }

        // ser user
        menstrualCycle.setUser(bodyWeightService.getUserByUsername(authentication.getName()));

        MenstrualCycle total = menstrualCycleService.getMenstrualCycleByUserIdAndNearestDate(authentication.getName());

        if(total != null && total.getEndDate().isAfter(menstrualCycle.getStartDate())){
            //update
            MenstrualCycle existing = new MenstrualCycle();
            existing.setId(total.getId());
            existing.setUser(menstrualCycleService.getUserByUsername(authentication.getName()));
            existing.setStartDate(menstrualCycle.getStartDate());
            existing.setEndDate(menstrualCycle.getEndDate());
            existing.setNotes(menstrualCycle.getNotes() != null ? menstrualCycle.getNotes() : "");
            menstrualCycleService.save(existing);
            return "redirect:/user/health?MenstrualCycleMess=menstrualCycleUpdatedSuccessfully";
        }else{
            //add new
            menstrualCycleService.save(menstrualCycle);
            return "redirect:/user/health?MenstrualCycleMess=menstrualCycleAddedSuccessfully";
        }


    }
}
