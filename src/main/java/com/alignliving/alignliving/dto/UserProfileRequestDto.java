package com.alignliving.alignliving.dto;

import com.alignliving.alignliving.entity.enums.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class UserProfileRequestDto {

    @Positive(message = "Min budget must be positive")
    private Double minBudget;

    @Positive(message = "Max budget must be positive")
    private Double maxBudget;

    @NotBlank(message = "Preferred area is required")
    @Size(max = 100)
    private String preferredArea;

    private LocalDate moveInDate;

    private PreferredRoomType preferredRoomType;
    private PreferredGender preferredGender;
    private Occupation occupation;
    private WorkMode workMode;

    @Min(value = 1, message = "Cleanliness level must be between 1 and 5")
    @Max(value = 5, message = "Cleanliness level must be between 1 and 5")
    private Integer cleanlinessLevel;

    private SleepSchedule sleepSchedule;
    private ChorePreference chorePreference;
    private GuestPolicy guestPolicy;
    private NoiseTolerance noiseTolerance;
    private AcPreference acPreference;
    private SharingPolicy sharingPolicy;
    private SocializingStyle socializingStyle;
    private SmokingPreference smokingPreference;
    private DrinkingPreference drinkingPreference;
    private PartyPreference partyPreference;
    private PetPreference petPreference;
    private DietaryPreference dietaryPreference;
    private CookingPreference cookingPreference;

    @Size(max = 500)
    private String bio;

    public UserProfileRequestDto() {}

    public Double getMinBudget() {
        return minBudget;
    }

    public void setMinBudget(Double minBudget) {
        this.minBudget = minBudget;
    }

    public Double getMaxBudget() {
        return maxBudget;
    }

    public void setMaxBudget(Double maxBudget) {
        this.maxBudget = maxBudget;
    }

    public String getPreferredArea() {
        return preferredArea;
    }

    public void setPreferredArea(String preferredArea) {
        this.preferredArea = preferredArea;
    }

    public LocalDate getMoveInDate() {
        return moveInDate;
    }

    public void setMoveInDate(LocalDate moveInDate) {
        this.moveInDate = moveInDate;
    }

    public PreferredRoomType getPreferredRoomType() {
        return preferredRoomType;
    }

    public void setPreferredRoomType(PreferredRoomType preferredRoomType) {
        this.preferredRoomType = preferredRoomType;
    }

    public PreferredGender getPreferredGender() {
        return preferredGender;
    }

    public void setPreferredGender(PreferredGender preferredGender) {
        this.preferredGender = preferredGender;
    }

    public Occupation getOccupation() {
        return occupation;
    }

    public void setOccupation(Occupation occupation) {
        this.occupation = occupation;
    }

    public WorkMode getWorkMode() {
        return workMode;
    }

    public void setWorkMode(WorkMode workMode) {
        this.workMode = workMode;
    }

    public Integer getCleanlinessLevel() {
        return cleanlinessLevel;
    }

    public void setCleanlinessLevel(Integer cleanlinessLevel) {
        this.cleanlinessLevel = cleanlinessLevel;
    }

    public SleepSchedule getSleepSchedule() {
        return sleepSchedule;
    }

    public void setSleepSchedule(SleepSchedule sleepSchedule) {
        this.sleepSchedule = sleepSchedule;
    }

    public ChorePreference getChorePreference() {
        return chorePreference;
    }

    public void setChorePreference(ChorePreference chorePreference) {
        this.chorePreference = chorePreference;
    }

    public GuestPolicy getGuestPolicy() {
        return guestPolicy;
    }

    public void setGuestPolicy(GuestPolicy guestPolicy) {
        this.guestPolicy = guestPolicy;
    }

    public NoiseTolerance getNoiseTolerance() {
        return noiseTolerance;
    }

    public void setNoiseTolerance(NoiseTolerance noiseTolerance) {
        this.noiseTolerance = noiseTolerance;
    }

    public AcPreference getAcPreference() {
        return acPreference;
    }

    public void setAcPreference(AcPreference acPreference) {
        this.acPreference = acPreference;
    }

    public SharingPolicy getSharingPolicy() {
        return sharingPolicy;
    }

    public void setSharingPolicy(SharingPolicy sharingPolicy) {
        this.sharingPolicy = sharingPolicy;
    }

    public SocializingStyle getSocializingStyle() {
        return socializingStyle;
    }

    public void setSocializingStyle(SocializingStyle socializingStyle) {
        this.socializingStyle = socializingStyle;
    }

    public SmokingPreference getSmokingPreference() {
        return smokingPreference;
    }

    public void setSmokingPreference(SmokingPreference smokingPreference) {
        this.smokingPreference = smokingPreference;
    }

    public DrinkingPreference getDrinkingPreference() {
        return drinkingPreference;
    }

    public void setDrinkingPreference(DrinkingPreference drinkingPreference) {
        this.drinkingPreference = drinkingPreference;
    }

    public PartyPreference getPartyPreference() {
        return partyPreference;
    }

    public void setPartyPreference(PartyPreference partyPreference) {
        this.partyPreference = partyPreference;
    }

    public PetPreference getPetPreference() {
        return petPreference;
    }

    public void setPetPreference(PetPreference petPreference) {
        this.petPreference = petPreference;
    }

    public DietaryPreference getDietaryPreference() {
        return dietaryPreference;
    }

    public void setDietaryPreference(DietaryPreference dietaryPreference) {
        this.dietaryPreference = dietaryPreference;
    }

    public CookingPreference getCookingPreference() {
        return cookingPreference;
    }

    public void setCookingPreference(CookingPreference cookingPreference) {
        this.cookingPreference = cookingPreference;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}