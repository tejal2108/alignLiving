package com.alignliving.alignliving.entity;

import com.alignliving.alignliving.entity.enums.*;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Budget & Location
    private Double minBudget;
    private Double maxBudget;

    @Column(length = 100)
    private String preferredArea;

    // Practical Move-In Details
    private LocalDate moveInDate;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PreferredRoomType preferredRoomType;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PreferredGender preferredGender;

    // Background & Work Style
    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private Occupation occupation;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private WorkMode workMode;

    // Daily Routine & Cleanliness
    private Integer cleanlinessLevel; // 1 to 5 scale

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private SleepSchedule sleepSchedule;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private ChorePreference chorePreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private GuestPolicy guestPolicy;

    // Noise, Comfort & Boundaries
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private NoiseTolerance noiseTolerance;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private AcPreference acPreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private SharingPolicy sharingPolicy;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private SocializingStyle socializingStyle;

    // Lifestyle Habits
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private SmokingPreference smokingPreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private DrinkingPreference drinkingPreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private PartyPreference partyPreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PetPreference petPreference;

    // Food & Kitchen Habits
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private DietaryPreference dietaryPreference;

    @Enumerated(EnumType.STRING)
    @Column(length = 25)
    private CookingPreference cookingPreference;

    @Column(length = 500)
    private String bio;

    public UserProfile() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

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